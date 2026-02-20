package exercicios.exercicio_cinco.src.entities;

public class Conta {
    private int numeroDaConta;
    private String nomeDoTitular;
    private double saldoDaConta;

    public Conta(int numeroDaConta, String nomeDoTitular) {
        this.numeroDaConta = numeroDaConta;
        this.nomeDoTitular = nomeDoTitular;
        saldoDaConta = 0;
    }

    public int getNumeroDaConta() {
        return numeroDaConta;
    }

    public String getNomeDoTitular() {
        return nomeDoTitular;
    }

    public void setNomeDoTitular(String nomeDoTitular) {
        this.nomeDoTitular = nomeDoTitular;
    }

    public double getSaldoDaConta() {
        return saldoDaConta;
    }

    public void Deposito(double valorDeposito){
        this.saldoDaConta += valorDeposito;
    }

    public void Saque(double valorSaque){
        this.saldoDaConta -= valorSaque + 5;
    }

    
    
    
}
