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

    @Test
    void convierteIIEnDos() {
        assertEquals(2, conversor.convertir("II"));
    }

    @Test
    void convierteIIIEnTres() {
        assertEquals(3, conversor.convertir("III"));
    }

    @Test
    void convierteVIEnSeis() {
        assertEquals(6, conversor.convertir("VI"));
    }

    @Test
    void convierteXVEnQuince() {
        assertEquals(15, conversor.convertir("XV"));
    }

    @Test
    void convierteMDCLXVIEnMilSeiscientosSesentaYSeis() {
        assertEquals(1666, conversor.convertir("MDCLXVI"));
    }
}
