package com.liverpool.orders.orders.domain.search;

import java.util.List;
import java.util.OptionalInt;
/**
 * Tolerant text matching for type-ahead search.
 *
 * <p>Both texts are normalized with {@link TextNormalizer} first. The result is a score where
 * <b>lower is better</b>:
 *
 * <ul>
 *   <li>0 - equal
 *   <li>1 - the candidate starts with the query
 *   <li>2 - the candidate contains the query
 *   <li>3 - the candidate contains the query once spaces are removed ({@code "playstation"} vs
 *       {@code "Play Station 5"})
 *   <li>4 or more - every query word matches some candidate word, by prefix or with a few typos
 *       (see {@link #score(String, String)})
 * </ul>
 *
 * <p>Typos allowed per word depend on its length: none up to 3 letters, 1 up to 6, and 2 from 7.
 * This keeps very short queries such as {@code "pl"} from matching unrelated words.
 */
public final class FuzzyMatcher {

  private static final int SCORE_EXACT = 0;
  private static final int SCORE_PREFIX = 1;
  private static final int SCORE_CONTAINS = 2;
  private static final int SCORE_COMPACT = 3;
  private static final int SHORT_WORD = 3;
  private static final int MEDIUM_WORD = 6;
  private static final int MAX_EDITS = 2;
  /**
   * Scores how well {@code candidate} matches {@code query}.
   *
   * @param query text typed by the user
   * @param candidate text to compare against
   * @return the score (lower is better), or empty when there is no match. A blank query matches
   *     everything with score 0; a blank candidate never matches a non-blank query.
   */
  public OptionalInt score(String query, String candidate) {
    String normalizedQuery = TextNormalizer.normalize(query);
    if (normalizedQuery.isEmpty()) {
      return OptionalInt.of(SCORE_EXACT);
    }
    String normalizedCandidate = TextNormalizer.normalize(candidate);
    if (normalizedCandidate.isEmpty()) {
      return OptionalInt.empty();
    }
    if (normalizedCandidate.equals(normalizedQuery)) {
      return OptionalInt.of(SCORE_EXACT);
    }
    if (normalizedCandidate.startsWith(normalizedQuery)) {
      return OptionalInt.of(SCORE_PREFIX);
    }
    if (normalizedCandidate.contains(normalizedQuery)) {
      return OptionalInt.of(SCORE_CONTAINS);
    }
    if (normalizedCandidate.replace(" ", "").contains(normalizedQuery.replace(" ", ""))) {
      return OptionalInt.of(SCORE_COMPACT);
    }
    return tokenScore(normalizedQuery, normalizedCandidate);
  }

  public boolean matches(String query, String candidate) {
    return score(query, candidate).isPresent();
  }
  /**
   * Word-by-word fallback: each query word must match at least one candidate word. The result is 3
   * plus the best word score of each query word, so it always ranks below the whole-text tiers.
   */
  private OptionalInt tokenScore(String normalizedQuery, String normalizedCandidate) {
    List<String> candidateWords = TextNormalizer.tokenize(normalizedCandidate);
    int total = SCORE_COMPACT;
    for (String queryWord : TextNormalizer.tokenize(normalizedQuery)) {
      int best = Integer.MAX_VALUE;
      for (String candidateWord : candidateWords) {
        best = Math.min(best, wordScore(queryWord, candidateWord));
      }
      if (best == Integer.MAX_VALUE) {
        return OptionalInt.empty();
      }
      total += best;
    }
    return OptionalInt.of(total);
  }
  /**
   * Scores one word pair: 1 for a prefix match, {@code 1 + distance} when the typo distance is
   * within the allowed edits, or {@link Integer#MAX_VALUE} for no match.
   *
   * <p>The distance is measured both against the whole candidate word and against its prefix of
   * the same length as the query word, so a partially typed word with a typo still matches ({@code
   * "logitec"} vs {@code "logitech"}).
   */
  private int wordScore(String queryWord, String candidateWord) {
    if (candidateWord.startsWith(queryWord)) {
      return 1;
    }
    int allowed = allowedEdits(queryWord.length());
    if (allowed == 0) {
      return Integer.MAX_VALUE;
    }
    String candidatePrefix =
        candidateWord.substring(0, Math.min(candidateWord.length(), queryWord.length()));
    int distance =
        Math.min(levenshtein(queryWord, candidatePrefix), levenshtein(queryWord, candidateWord));
    return distance <= allowed ? 1 + distance : Integer.MAX_VALUE;
  }

  private static int allowedEdits(int wordLength) {
    if (wordLength <= SHORT_WORD) {
      return 0;
    }
    return wordLength <= MEDIUM_WORD ? 1 : MAX_EDITS;
  }
  /**
   * Levenshtein distance (insertions, deletions and substitutions), computed with two rows to use
   * O(n) memory.
   */
  static int levenshtein(String left, String right) {
    int[] previous = new int[right.length() + 1];
    int[] current = new int[right.length() + 1];
    for (int j = 0; j <= right.length(); j++) {
      previous[j] = j;
    }
    for (int i = 1; i <= left.length(); i++) {
      current[0] = i;
      for (int j = 1; j <= right.length(); j++) {
        int cost = left.charAt(i - 1) == right.charAt(j - 1) ? 0 : 1;
        current[j] =
            Math.min(Math.min(current[j - 1] + 1, previous[j] + 1), previous[j - 1] + cost);
      }
      int[] swap = previous;
      previous = current;
      current = swap;
    }
    return previous[right.length()];
  }
}
