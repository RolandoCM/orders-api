package com.liverpool.orders.orders.domain.search;

import java.text.Normalizer;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;

/**
 * Text Normalizer
 *
 */
public final class TextNormalizer {

  private static final Pattern DIACRITICS = Pattern.compile("\\p{M}+");
  private static final Pattern APOSTROPHES = Pattern.compile("[\\u00B4'\\u2018\\u2019`]");
  private static final Pattern SEPARATORS = Pattern.compile("[^a-z0-9]+");

  private TextNormalizer() {}

  /**
   * Normaliza un texto según las reglas de la clase.
   *
   * @param text texto original (puede ser {@code null})
   * @return texto normalizado; cadena vacía si la entrada es nula o vacía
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
   * Normaliza el texto y lo divide en palabras.
   *
   * @param text texto original
   * @return palabras normalizadas; lista vacía si no hay contenido
   */
  public static List<String> tokenize(String text) {
    String normalized = normalize(text);
    return normalized.isEmpty() ? List.of() : Arrays.asList(normalized.split(" "));
  }
}
