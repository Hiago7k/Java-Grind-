package Exercicio03;

public class Main {
    static void main() {
        try {
            Pessoa pessoa = new Pessoa("Hiago", 150);
            System.out.println(pessoa);
        }catch (IllegalArgumentException e){
            System.out.printf("Ops: %s%n", e.getMessage());
        }
    }
}
