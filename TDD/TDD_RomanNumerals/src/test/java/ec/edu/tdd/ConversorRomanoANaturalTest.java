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

    @Test
    void convierteIVEnCuatro() {
        assertEquals(4, conversor.convertir("IV"));
    }

    @Test
    void convierteIXEnNueve() {
        assertEquals(9, conversor.convertir("IX"));
    }

    @Test
    void convierteXLEnCuarenta() {
        assertEquals(40, conversor.convertir("XL"));
    }

    @Test
    void convierteXCEnNoventa() {
        assertEquals(90, conversor.convertir("XC"));
    }

    @Test
    void convierteCDEnCuatrocientos() {
        assertEquals(400, conversor.convertir("CD"));
    }

    @Test
    void convierteCMEnNovecientos() {
        assertEquals(900, conversor.convertir("CM"));
    }
}
