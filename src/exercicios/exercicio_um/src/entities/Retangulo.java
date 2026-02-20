package exercicios.exercicio_um.src.entities;

public class Retangulo {
    public double largura;
    public double altura;

    public static double Area(double x, double y) {
        return x * y;
    }

    public static double Perimetro(double x, double y) {
        return 2 * (x + y);
    }

    public static double Diagonal(double x, double y) {
        return Math.sqrt(Math.pow(x, 2) + Math.pow(y, 2));
    }

    public String toString() {
        return "\nÁrea: " + String.format("%.2f", Area(largura, altura)) +
                "\nPerimetro: " + String.format("%.2f", Perimetro(largura, altura)) +
                "\nDiagonal: " + String.format("%.2f", Diagonal(largura, altura));
    }

}
