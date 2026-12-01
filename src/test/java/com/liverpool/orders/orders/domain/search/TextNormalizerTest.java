package com.liverpool.orders.orders.domain.search;


import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;
import org.junit.jupiter.api.Test;

class TextNormalizerTest {

    @Test
    void removesAccentsAndUppercase() {
        assertEquals("liverpool angelopolis", TextNormalizer.normalize("Liverpool Angelópolis"));
        assertEquals("pantalon", TextNormalizer.normalize("PANTALÓN"));
    }

    @Test
    void removesApostrophesIncludingLooseAcuteAccent() {
        assertEquals("pantalon levis", TextNormalizer.normalize("Pantalón Levi´s"));
        assertEquals("levis", TextNormalizer.normalize("Levi's"));
    }

    @Test
    void collapsesCommasAndRepeatedSpaces() {
        assertEquals("l santa fe", TextNormalizer.normalize("L  SANTA FE"));
        assertEquals("zelda breathe of the wild", TextNormalizer.normalize("Zelda: Breathe, of the Wild"));
    }

    @Test
    void handlesNullAndBlank() {
        assertEquals("", TextNormalizer.normalize(null));
        assertEquals("", TextNormalizer.normalize("   "));
        assertEquals(List.of(), TextNormalizer.tokenize(null));
    }

    @Test
    void tokenizesNormalizedText() {
        assertEquals(List.of("play", "station", "5"), TextNormalizer.tokenize("Play  Station, 5"));
    }
}
