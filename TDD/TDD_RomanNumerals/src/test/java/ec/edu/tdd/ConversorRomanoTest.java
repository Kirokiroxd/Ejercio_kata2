
package ec.edu.tdd;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class ConversorRomanoTest {

    @Test
    void convierteUnoEnI() {
        ConversorRomano conversor = new ConversorRomano();
        assertEquals("I", conversor.convertir(1));
    }

    @Test
    void convierteDosEnII() {
        ConversorRomano conversor = new ConversorRomano();
        assertEquals("II", conversor.convertir(2));
    }

    @Test
    void convierteTresEnIII() {
        ConversorRomano conversor = new ConversorRomano();
        assertEquals("III", conversor.convertir(3));
    }

    @Test
    void convierteCuatroEnIV() {
        ConversorRomano conversor = new ConversorRomano();
        assertEquals("IV", conversor.convertir(4));
    }

    @Test
    void convierteCincoEnV() {
        ConversorRomano conversor = new ConversorRomano();
        assertEquals("V", conversor.convertir(5));
    }

    @ParameterizedTest
    @CsvSource({
        "6, VI",
        "7, VII",
        "8, VIII",
        "9, IX",
        "10, X",
        "14, XIV",
        "19, XIX",
        "40, XL",
        "44, XLIV",
        "49, XLIX",
        "90, XC",
        "99, XCIX",
        "400, CD",
        "900, CM",
        "944, CMXLIV",
        "1987, MCMLXXXVII",
        "1994, MCMXCIV",
        "3999, MMMCMXCIX"
    })
    void convierteNumerosRepresentativos(int numero, String esperado) {
        ConversorRomano conversor = new ConversorRomano();
        assertEquals(esperado, conversor.convertir(numero));
    }

    @Test
    void rechazaNumeroCero() {
        ConversorRomano conversor = new ConversorRomano();

        assertThrows(
            IllegalArgumentException.class,
            () -> conversor.convertir(0)
        );
    }

    @Test
    void rechazaNumeroMayorA3999() {
        ConversorRomano conversor = new ConversorRomano();

        assertThrows(
            IllegalArgumentException.class,
            () -> conversor.convertir(4000)
        );
    }

}
