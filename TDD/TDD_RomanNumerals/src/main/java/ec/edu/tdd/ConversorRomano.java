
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
}
