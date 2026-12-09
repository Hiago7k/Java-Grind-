package Exercicio05;

public class Main {
    static void main() {
        try {
            Produto teclado = new Produto("Teclado", 2);
            teclado.vender(3);
            System.out.printf("Operação concluída%n");
            System.out.printf("Estoque do produto após operação %d%n", teclado.getQuantidadeEstoque());
        }catch (IllegalArgumentException | EstoqueInsuficienteException e){

            System.out.printf("Operação cancelada %n");
            System.out.printf("-----------------------------------------%n");
            System.out.printf("%s%n", e.getMessage());
        }
    }
}
