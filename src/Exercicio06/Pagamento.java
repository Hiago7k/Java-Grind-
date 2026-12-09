package Exercicio06;

import java.time.OffsetDateTime;
import java.time.format.DateTimeFormatter;

public class Pagamento {
    private Cartao cartao;
    private OffsetDateTime dataPagamento;


    public Pagamento(Cartao cartao) {
        if (cartao == null){
            throw new IllegalArgumentException("Pagamento inválido!");
        }

        this.cartao = cartao;
        this.dataPagamento = OffsetDateTime.now();
    }

    public Cartao getCartao() {
        return cartao;
    }

    public String getDataPagamento() {
        return dataPagamento.format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ssXXX"));
    }

    @Override
    public String toString() {
        return String.format("Pagamento - | %s | Data %s",
                this.cartao,
                this.getDataPagamento()
                );
    }
}
