package exercicios.exercicio_tres.entities;

public class Aluno {
    public String nome;
    public double notaUm;
    public double notaDois;
    public double notaTres;

    public static double NotaFinal(double notaUm, double notaDois, double notaTres) {
        return notaUm + notaDois + notaTres;
    }

    public String toString() {
        String aprovacao = "";
        double faltando = 0;
        double notaFinal = NotaFinal(notaUm, notaDois, notaTres);
        if (notaFinal > 60) {
            aprovacao = "\nPASS";
            return "Nota Final: " + String.format("%.2f", notaFinal) + aprovacao;
        } else {
            aprovacao = "\nFAILED";
            faltando = NotaFinal(notaUm, notaDois, notaTres) - 60;
            faltando = Math.abs(faltando);
            return "Nota Final: " + String.format("%.2f", notaFinal) + aprovacao +
             "\nFaltando: " + String.format("%.2f", faltando);
        }
    }
}
