package Exercicio07;

import java.util.LinkedList;

public class AutenticaoService {
    private LinkedList<Usuario> usuarios = new LinkedList<>();

    // ---- Dados Mock Apenas para Teste ----
    public void dadosMock() {
        usuarios.add(new Usuario("admin@gmail.com", "1234"));
        usuarios.add(new Usuario("feijao@gmail.com", "feijao"));
        usuarios.add(new Usuario("jose@gmail.com", "jose123"));
    }


    public void autenticar(String email, String senha) {
        int contadorEmail = 0;
        int contadorSenha = 0;


        for (Usuario usuario : usuarios) {
            if (usuario.getEmail().equals(email)) {
                if (usuario.getSenha().equals(senha)) {
                    System.out.printf("Usuário Autenticado%n");
                } else {
                    throw new SenhaInvalidaException("senha incorreta");
                }
            } else {
                contadorEmail++;
            }
        }

        if (contadorEmail == usuarios.size()) {
            throw new UsuarioNaoEncontradoException("Usuário não cadastrado!");
        }

    }


}
