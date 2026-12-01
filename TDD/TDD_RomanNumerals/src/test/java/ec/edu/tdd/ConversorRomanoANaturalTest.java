package ec.edu.tdd;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ConversorRomanoANaturalTest {

    private ConversorRomano conversor;

    @BeforeEach
    void configurar() {
        conversor = new ConversorRomano();
    }

    @ParameterizedTest
    @CsvSource({
        "I, 1",
        "V, 5",
        "X, 10",
        "L, 50",
        "C, 100",
        "D, 500",
        "M, 1000"
    })
    void convierteSimbolosBasicosIndividuales(String romano, int esperado) {
        assertEquals(esperado, conversor.convertir(romano));
    }

    @ParameterizedTest
    @CsvSource({
        "II, 2",
        "III, 3",
        "VI, 6",
        "XV, 15",
        "MDCLXVI, 1666"
    })
    void convierteNumerosFormadosPorSuma(String romano, int esperado) {
        assertEquals(esperado, conversor.convertir(romano));
    }

    @ParameterizedTest
    @CsvSource({
        "IV, 4",
        "IX, 9",
        "XL, 40",
        "XC, 90",
        "CD, 400",
        "CM, 900"
    })
    void convierteNumerosConNotacionSustractiva(String romano, int esperado) {
        assertEquals(esperado, conversor.convertir(romano));
    }

    @Test
    void convierteXIVEnCatorce() {
        assertEquals(14, conversor.convertir("XIV"));
    }

    @Test
    void convierteXLIIEnCuarentaYDos() {
        assertEquals(42, conversor.convertir("XLII"));
    }

    @Test
    void convierteXCIXEnNoventaYNueve() {
        assertEquals(99, conversor.convertir("XCIX"));
    }

    @Test
    void convierteMCMXCIVEnMilNovecientosNoventaYCuatro() {
        assertEquals(1994, conversor.convertir("MCMXCIV"));
    }

    @Test
    void convierteMMXXVIEnDosMilVeintiseis() {
        assertEquals(2026, conversor.convertir("MMXXVI"));
    }

    @Test
    void convierteMMMCMXCIXEnTresMilNovecientosNoventaYNueve() {
        assertEquals(3999, conversor.convertir("MMMCMXCIX"));
    }
}
