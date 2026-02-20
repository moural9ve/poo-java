package exercicios.exercicio_dois.src.entities;

public class Funcionario {
    public String nome;
    public double salarioBruto;
    public double taxa;

    public static double SalarioLiquido(double x, double y) {
        return x - y;
    }

    public static double AumentoSalarial(double porcentagem, double x) {
        return x + (x * porcentagem / 100);
    }

    public String toString() {
        return nome +
                ", R$" + String.format("%.2f", SalarioLiquido(salarioBruto, taxa));
    }
}
