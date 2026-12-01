
package ec.edu.tdd;

public class ConversorRomano {

    private static final int[] VALORES = {
        1000, 900, 500, 400,
        100, 90, 50, 40,
        10, 9, 5, 4, 1
    };

    private static final String[] SIMBOLOS = {
        "M", "CM", "D", "CD",
        "C", "XC", "L", "XL",
        "X", "IX", "V", "IV", "I"
    };

    public String convertir(int numero) {

        if (numero < 1 || numero > 3999) {
            throw new IllegalArgumentException(
                "El número debe estar entre 1 y 3999."
            );
        }

        StringBuilder resultado = new StringBuilder();

        for (int i = 0; i < VALORES.length; i++) {

            while (numero >= VALORES[i]) {
                resultado.append(SIMBOLOS[i]);
                numero -= VALORES[i];
            }
        }

        return resultado.toString();
    }

    public int convertir(String romano) {
        if (romano.length() == 2) {
            int primero = obtenerValorSimbolo(romano.charAt(0));
            int segundo = obtenerValorSimbolo(romano.charAt(1));
            if (esNotacionSustractiva(primero, segundo)) {
                return segundo - primero;
            }
        }

        int total = 0;
        for (char simbolo : romano.toCharArray()) {
            total += obtenerValorSimbolo(simbolo);
        }
        return total;
    }

    private boolean esNotacionSustractiva(int valorActual, int valorSiguiente) {
        return valorActual < valorSiguiente;
    }

    private int obtenerValorSimbolo(char simbolo) {
        return switch (simbolo) {
            case 'I' -> 1;
            case 'V' -> 5;
            case 'X' -> 10;
            case 'L' -> 50;
            case 'C' -> 100;
            case 'D' -> 500;
            case 'M' -> 1000;
            default -> 0;
        };
    }
}
