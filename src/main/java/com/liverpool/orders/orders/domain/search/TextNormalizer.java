package com.liverpool.orders.orders.domain.search;

import java.text.Normalizer;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;

/**
 * Normalizes text so that searches ignore formatting differences.
 *
 * <p>Rules, in order:
 *
 * <ol>
 *   <li>Remove accents and other diacritics ({@code "Angelópolis" -> "Angelopolis"}).
 *   <li>Convert to lower case.
 *   <li>Remove apostrophes, including the loose acute accent used in the source data ({@code
 *       "levi´s" -> "levis"}).
 *   <li>Replace commas, hyphens and any other non-alphanumeric character with a space, and collapse
 *       repeated spaces ({@code "L  SANTA FE" -> "l santa fe"}).
 * </ol>
 */
public final class TextNormalizer {

  // Patterns for normalization. The order of the rules is important, so we keep them separate.
  private static final Pattern DIACRITICS = Pattern.compile("\\p{M}+");
  private static final Pattern APOSTROPHES = Pattern.compile("[\\u00B4'\\u2018\\u2019`]");
  private static final Pattern SEPARATORS = Pattern.compile("[^a-z0-9]+");

  private TextNormalizer() {}

  /**
   * Applies the normalization rules described in the class documentation.
   *
   * @param text original text; may be {@code null}
   * @return normalized text, or an empty string when the input is {@code null} or blank
   */
  public static String normalize(String text) {
    if (text == null || text.isBlank()) {
      return "";
    }
    String decomposed = Normalizer.normalize(text, Normalizer.Form.NFD);
    String withoutAccents = DIACRITICS.matcher(decomposed).replaceAll("");
    String lowerCase = withoutAccents.toLowerCase(Locale.ROOT);
    String withoutApostrophes = APOSTROPHES.matcher(lowerCase).replaceAll("");
    return SEPARATORS.matcher(withoutApostrophes).replaceAll(" ").trim();
  }

  /**
   * Normalizes the text and splits it into words.
   *
   * @param text original text; may be {@code null}
   * @return normalized words, or an empty list when there is no content
   */
  public static List<String> tokenize(String text) {
    String normalized = normalize(text);
    return normalized.isEmpty() ? List.of() : Arrays.asList(normalized.split(" "));
  }
}
