package Exercicio05;

public class Produto {
    private String nome;
    private int quantidadeEstoque;

    public Produto(String nome, int quantidadeEstoque) {

        if (nome == null || nome.isEmpty()) {
            throw new IllegalArgumentException("Nome invalido!");
        }

        if (quantidadeEstoque < 0) {
            throw new IllegalArgumentException("Estoque inicial não pode ser negativo");
        }


        this.nome = nome;
        this.quantidadeEstoque = quantidadeEstoque;
    }

    public void vender(int quantidade) {
        if (quantidade <= 0) {
            throw new IllegalArgumentException("Não pode Vender quantidade negativa");
        }

        if (quantidade > this.quantidadeEstoque) {
            throw new EstoqueInsuficienteException(String.format("Erro o produto %s, não possui estoque suficiente, atualmente estoque é de %d%n",
                    this.getNome(),
                    this.getQuantidadeEstoque()));
        }

        this.quantidadeEstoque -= quantidade;

    }


    public String getNome() {
        return nome;
    }

    public int getQuantidadeEstoque() {
        return quantidadeEstoque;
    }

    @Override
    public String toString() {
        return String.format("Produto Info: %s | estoque %d %n", this.getNome(), this.getQuantidadeEstoque());
    }
}
