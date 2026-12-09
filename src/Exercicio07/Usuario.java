package Exercicio07;

public class Usuario {
    private String email;
    private String senha;

    public Usuario(String email, String senha) {
        if (email == null || email.isEmpty()){
            throw new IllegalArgumentException("Email inválido!");
        }

        if (senha == null || senha.isEmpty()){
            throw new IllegalArgumentException("senha inválido!");
        }

        this.email = email;
        this.senha = senha;
    }

    public String getEmail() {
        return email;
    }

    public String getSenha() {
        return senha;
    }

    @Override
    public String toString() {
        return String.format("senha: %s | email: %s",
                this.getSenha(),
                this.getEmail()
                );
    }
}
