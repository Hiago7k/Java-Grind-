package Exercicio04;

import java.util.Scanner;

public class Main {
    static void main() {
        Scanner teclado = new Scanner(System.in);
        ContaBancaria account = new ContaBancaria("Jarry", 2000.0);

        System.out.printf("Bem vindo Sr %s digite o valor que deseja sacar%n", account.getTitular());
        double valor = teclado.nextDouble();


        try {
            account.sacar(valor);
            System.out.printf("saque confirmado%n");

        } catch (IllegalArgumentException e) {
            System.out.printf("Operação cancelada! %s%n", e.getMessage());
        }
    }
}
