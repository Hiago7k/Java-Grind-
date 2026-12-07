package Exceptions;

public class RunTimeExceptionTest02 {
    static void main() {
        System.out.println(divisao(4, 0));
    }


    // runtime excpetion não somos obrigados a fazer o tratamento
    private static int divisao(int a, int b) {
       if (b == 0){
            throw  new RuntimeException("Argumento ilegal, não pode ser 0");
       }
        // o código abaixo do if não vai ser executado
        // ah não ser que b seja falso

        try {
            return a / b;
        } catch (ArithmeticException e) {
            e.printStackTrace();
        }
        // return 0; // retona 0 pra main
        return 0;
    }
}
