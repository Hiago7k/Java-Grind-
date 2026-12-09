package Exercicio04;

public class ContaBancaria {
    private String titular;
    private double saldo;

    public ContaBancaria(String titular, double saldo) {
        this.titular = titular;
        this.saldo = saldo;
    }

    public String getTitular() {
        return titular;
    }

    public double getSaldo() {
        return saldo;
    }

    public void sacar(double valor){
        if (valor <=0){
            throw  new IllegalArgumentException("Erro Valor deve ser positivo");
        }

        if (valor > this.saldo){
            throw  new IllegalArgumentException("ERRO saldo insuficiente para realizar o saque");
        }


        this.saldo -= valor;
        System.out.printf("saldo após o saque R$ %.2f %n", this.saldo);
    }
}
