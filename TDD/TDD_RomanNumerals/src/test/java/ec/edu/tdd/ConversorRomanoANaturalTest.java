package ec.edu.tdd;

import org.junit.jupiter.api.BeforeEach;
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

    @ParameterizedTest
    @CsvSource({
        "XIV, 14",
        "XLII, 42",
        "XCIX, 99",
        "MCMXCIV, 1994",
        "MMXXVI, 2026",
        "MMMCMXCIX, 3999"
    })
    void convierteNumerosCompuestosComplejos(String romano, int esperado) {
        assertEquals(esperado, conversor.convertir(romano));
    }
}
