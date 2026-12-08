package TestandoExceptions;

public class Pessoa {
    private String nome;
    private int idade;

    public Pessoa(String nome, int idade) {
        if (idade <= 0){
            throw new IllegalArgumentException("idade inválida!");
        }

        if (nome == null || nome.isEmpty()){
            throw new IllegalArgumentException("Nome inválido");
        }

        this.nome = nome;
        this.idade = idade;
    }

    public String getNome() {
        return nome;
    }

    public int getIdade() {
        return idade;
    }

    @Override
    public String toString() {
        return String.format("Nome: %s | Idade %d%n",
                getNome(),
                getIdade());
    }
}
