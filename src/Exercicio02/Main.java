package Exercicio02;

import java.util.Scanner;

public class Main {
    static void main() {
        Scanner teclado = new Scanner(System.in);

        System.out.printf("Digite algo%n");
        String texto = teclado.nextLine();

        try {
            System.out.println(conversor(texto));
            System.out.printf("Sucesso%n");
        }catch (NumberFormatException e){
            System.out.printf("Ops: %n%s", e.getMessage());
        }
    }

    public static int conversor(String texto) {
        int numero = 0;
        numero = Integer.parseInt(texto);
        return numero;
    }
}
