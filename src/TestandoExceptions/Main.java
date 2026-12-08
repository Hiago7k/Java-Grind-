package TestandoExceptions;

import java.util.Scanner;

public class Main {
    static void main() {
        Scanner teclado = new Scanner(System.in);

        System.out.printf("Digite o nome da pessoa%n");
        String nome = teclado.nextLine();

        System.out.printf("Digite a idade da pessoa%n");
        int idade = teclado.nextInt();


        try {
            Pessoa pessoa = new Pessoa(nome, idade);
            System.out.printf("Detalhes -> %s%n", pessoa);

        } catch (IllegalArgumentException e) {
            e.getStackTrace();
        }

        System.out.printf("Segue o fluxo%n");

    }
}
