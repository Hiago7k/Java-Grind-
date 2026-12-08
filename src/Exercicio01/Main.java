package Exercicio01;

import java.util.Scanner;

public class Main {
    static void main() {
        Scanner telcado = new Scanner(System.in);
        System.out.printf("Digite o Dividendo%n");
        int num1 = telcado.nextInt();

        System.out.printf("Digite o divisor%n");
        int num2 = telcado.nextInt();
        try {
            System.out.println(dividir(num1, num2));
        }catch (ArithmeticException e){
            System.out.printf("Ops! %s%n", e.getMessage());
        }

    }

    public static int dividir(int num1, int num2) {
        if (num2 == 0) {
            throw new ArithmeticException("Divisor não pode ser 0");
        }

        return num1 / num2;
    }
}
