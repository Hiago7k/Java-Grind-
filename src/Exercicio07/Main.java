package Exercicio07;

public class Main {
    static void main() {

        try {
            AutenticaoService autenticaoService = new AutenticaoService();
            autenticaoService.dadosMock();

            String email = "jose@gmail.com";
            String senha = "jose123";

            autenticaoService.autenticar(email, senha);
            System.out.printf("----- Bem Vindo -----%n");
        } catch (IllegalArgumentException | SenhaInvalidaException | UsuarioNaoEncontradoException e) {
            System.out.printf("Falha na autenticação%n");
            System.out.printf("----------------------------------------------%n");
            System.out.printf("%s%n", e.getMessage());
        }

    }
}
