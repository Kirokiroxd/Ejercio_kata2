package ec.edu.tdd;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ConversorRomanoANaturalTest {

    @Test
    void convierteIEnUno() {
        ConversorRomano conversor = new ConversorRomano();
        assertEquals(1, conversor.convertir("I"));
    }

    @Test
    void convierteVEnCinco() {
        ConversorRomano conversor = new ConversorRomano();
        assertEquals(5, conversor.convertir("V"));
    }

    @Test
    void convierteXEnDiez() {
        ConversorRomano conversor = new ConversorRomano();
        assertEquals(10, conversor.convertir("X"));
    }

    @Test
    void convierteLEnCincuenta() {
        ConversorRomano conversor = new ConversorRomano();
        assertEquals(50, conversor.convertir("L"));
    }

    @Test
    void convierteCEnCien() {
        ConversorRomano conversor = new ConversorRomano();
        assertEquals(100, conversor.convertir("C"));
    }

    @Test
    void convierteDEnQuinientos() {
        ConversorRomano conversor = new ConversorRomano();
        assertEquals(500, conversor.convertir("D"));
    }

    @Test
    void convierteMEnMil() {
        ConversorRomano conversor = new ConversorRomano();
        assertEquals(1000, conversor.convertir("M"));
    }
}
