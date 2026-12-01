package ec.edu.tdd;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

@DisplayName("Parte 2: Conversión de números romanos a naturales")
class ConversorRomanoANaturalTest {

    private ConversorRomano conversor;

    @BeforeEach
    void configurar() {
        conversor = new ConversorRomano();
    }

    @ParameterizedTest(name = "{0} -> {1}")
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

    @ParameterizedTest(name = "{0} -> {1}")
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

    @ParameterizedTest(name = "{0} -> {1}")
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

    @ParameterizedTest(name = "{0} -> {1}")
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

    @ParameterizedTest(name = "Normaliza \"{0}\" -> {1}")
    @CsvSource({
        "'xiv', 14",
        "'mcmxciv', 1994",
        "'McMxCiV', 1994",
        "'  XLII  ', 42",
        "'  ix\t', 9"
    })
    void convierteEntradasConMinusculasYEspacios(String romano, int esperado) {
        assertEquals(esperado, conversor.convertir(romano));
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {"   ", "\t\n"})
    void rechazaEntradasNulasOVacias(String entradaInvalida) {
        assertThrows(
            IllegalArgumentException.class,
            () -> conversor.convertir(entradaInvalida)
        );
    }

    @ParameterizedTest(name = "Rechaza entrada inválida \"{0}\"")
    @ValueSource(strings = {
        "ABCD",
        "123",
        "X1V",
        "X V",
        "IIII",
        "VV",
        "IC",
        "MMMM"
    })
    void rechazaCaracteresYSecuenciasRomanasInvalidas(String entradaInvalida) {
        assertThrows(
            IllegalArgumentException.class,
            () -> conversor.convertir(entradaInvalida)
        );
    }
}
