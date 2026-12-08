package Exercicio03;

public class Pessoa {
    private String nome;
    private int idade;

    public Pessoa(String nome, int idade) {

        if (nome == null || nome.isEmpty()){
            throw new IllegalArgumentException("Nome inválido!");
        }

        if (idade < 0 || idade > 120){
            throw new IllegalArgumentException("Idade deve estar entre 0 a 120 anos");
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
        return String.format("Dados %s %d%n", getNome(), getIdade());
    }
}
