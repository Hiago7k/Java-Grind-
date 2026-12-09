package Exercicio06;

public class Cartao {
    private int numeroCartao;
    private double limiteDisponivel;

    public Cartao(double limiteDisponivel, int numeroCartao) {

        if (numeroCartao <= 0) {
            throw new IllegalArgumentException("Numero cartão deve ser positivo");
        }

        String numeroTexto = Integer.toString(numeroCartao);
        if (numeroTexto.length() <= 3) {
            throw new IllegalArgumentException("Numero do cartão deve ter no mínimo 4 digitos");
        }

        if (limiteDisponivel < 0) {
            throw new IllegalArgumentException("Limite do cartão não pode ser negativo");
        }

        this.limiteDisponivel = limiteDisponivel;
        this.numeroCartao = numeroCartao;
    }

    public void pagar(double valor) {
        if (valor <= 0) {
            throw new PagamentoException("Valor de pagamento R$ inválido!");
        }

        if (valor > this.limiteDisponivel) {
            throw new PagamentoException(String.format("Você não possui limite suficiente para realizar o pagamento! Limite atual é de R$ %.2f%n", this.getLimiteDisponivel()
            ));
        }

       this.limiteDisponivel -= valor;


    }

    public int getNumeroCartao() {
        return numeroCartao;
    }

    public double getLimiteDisponivel() {
        return limiteDisponivel;
    }

    @Override
    public String toString() {
        return String.format("Cartão: Numero Conta %d - Limite disponível  R$ %.2f",
                this.getNumeroCartao(),
                this.getLimiteDisponivel()
        );
    }
}
