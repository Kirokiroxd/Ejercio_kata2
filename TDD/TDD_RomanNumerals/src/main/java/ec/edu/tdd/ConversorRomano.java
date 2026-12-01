
package ec.edu.tdd;

import java.util.Locale;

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
        if (romano == null || romano.isBlank()) {
            throw new IllegalArgumentException(
                "El número romano no puede ser nulo ni estar vacío."
            );
        }

        String normalizado = romano.strip().toUpperCase(Locale.ROOT);
        if (!normalizado.matches("^M{0,3}(CM|CD|D?C{0,3})(XC|XL|L?X{0,3})(IX|IV|V?I{0,3})$")) {
            throw new IllegalArgumentException(
                "El número romano ingresado no es válido: " + romano
            );
        }

        int total = 0;
        int valorDerecha = 0;

        for (int i = normalizado.length() - 1; i >= 0; i--) {
            int valorActual = obtenerValorSimbolo(normalizado.charAt(i));
            total += esNotacionSustractiva(valorActual, valorDerecha)
                ? -valorActual
                : valorActual;
            valorDerecha = valorActual;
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
            default -> throw new IllegalArgumentException(
                "Símbolo romano inválido: " + simbolo
            );
        };
    }
}
