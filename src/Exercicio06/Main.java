package Exercicio06;

public class Main {
    static void main() {

        try {
            Cartao chroma = new Cartao(3500, 5433);
            chroma.pagar(3000);

            Pagamento pagamento = new Pagamento(chroma);
            System.out.printf("Operações sucedidas%n");

            System.out.printf("%s%n", pagamento);

        } catch (IllegalArgumentException | PagamentoException e) {
            System.out.printf("Operação cancelada %n");

            System.out.printf("**********************************%n");
            System.out.printf("%s %n", e.getMessage());
        }
    }
}
