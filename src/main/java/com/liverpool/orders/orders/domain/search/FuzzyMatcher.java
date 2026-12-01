package com.liverpool.orders.orders.domain.search;

import java.util.List;
import java.util.OptionalInt;

public final class FuzzyMatcher {

  private static final int SCORE_EXACT = 0;
  private static final int SCORE_PREFIX = 1;
  private static final int SCORE_CONTAINS = 2;
  private static final int SCORE_COMPACT = 3;
  private static final int SHORT_WORD = 3;
  private static final int MEDIUM_WORD = 6;
  private static final int MAX_EDITS = 2;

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
