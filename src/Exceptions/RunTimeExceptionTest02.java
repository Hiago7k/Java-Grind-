package Exceptions;

public class RunTimeExceptionTest02 {
    static void main() {

        divisao(4, 0);¶
    }

    /**
     *
     * @param a
     * @param b pode ser 0
     * @throws IllegalArgumentException caso b seja 0
     */

    private static int divisao(int a, int b) throws IllegalArgumentException {
        if (b == 0) {
            throw new IllegalArgumentException("Argumento ilegal, não pode ser 0");
        }
        return a / b;
    }
}
