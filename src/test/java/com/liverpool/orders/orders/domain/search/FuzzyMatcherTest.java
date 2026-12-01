package com.liverpool.orders.orders.domain.search;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FuzzyMatcherTest {

    private final FuzzyMatcher matcher = new FuzzyMatcher();

    @Test
    void typeAheadPrefixMatches() {
        assertTrue(matcher.matches("pla", "Play Station 5"));
        assertTrue(matcher.matches("Lapt", "Laptop Lenovo thinkpad"));
    }

    @Test
    void ignoresAccentsCaseCommasAndApostrophes() {
        assertTrue(matcher.matches("pantalon levis", "Pantalón Levi´s"));
        assertTrue(matcher.matches("ANGELOPOLIS", "Liverpool Angelópolis"));
        assertTrue(matcher.matches("zelda, breathe", "Zelda: Breathe of the Wild"));
        assertTrue(matcher.matches("santa fe", "L  SANTA FE"));
    }

    @Test
    void ignoresSpacesInsideWords() {
        assertTrue(matcher.matches("playstation", "Play Station 5"));
    }

    @Test
    void toleratesMinorTypos() {
        assertTrue(matcher.matches("logitec", "Mouse logitech"));
        assertTrue(matcher.matches("celular", "Celula iPhone 14"));
        assertTrue(matcher.matches("caballero", "Playera cabellero Levi´s"));
        assertTrue(matcher.matches("anjelopolis", "Liverpool Angelópolis"));
        assertTrue(matcher.matches("tecaldo", "Teclado logitech"));
    }

    @Test
    void doesNotMatchUnrelatedText() {
        assertFalse(matcher.matches("xbox", "Play Station 5"));
        assertFalse(matcher.matches("mouse", "Monitor Acer 24 pulgadas"));
        assertFalse(matcher.matches("toluca", "Liverpool Parque Puebla"));
    }

    @Test
    void shortWordsRequireExactPrefix() {
        assertFalse(matcher.matches("pz", "Play Station 5"));
    }

    @Test
    void exactMatchScoresBetterThanFuzzy() {
        int exact = matcher.score("mouse logitech", "Mouse logitech").getAsInt();
        int fuzzy = matcher.score("mose logitec", "Mouse logitech").getAsInt();
        assertTrue(exact < fuzzy);
    }

    @Test
    void emptyQueryMatchesEverything() {
        assertEquals(0, matcher.score("  ", "cualquier cosa").getAsInt());
    }

    @Test
    void levenshteinDistance() {
        assertEquals(0, FuzzyMatcher.levenshtein("abc", "abc"));
        assertEquals(1, FuzzyMatcher.levenshtein("logitec", "logitech"));
        assertEquals(3, FuzzyMatcher.levenshtein("kitten", "sitting"));
    }
}
