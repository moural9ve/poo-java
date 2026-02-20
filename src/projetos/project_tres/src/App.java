package projetos.project_tres.src;

import java.util.Scanner;

import projetos.project_tres.src.util.Calculator;

public class App {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Calculator calc = new Calculator();
        System.out.print("Digite o raio: ");
        double raio = sc.nextDouble();
        double c = calc.circunferencia(raio);
        double v = calc.volume(raio);

        System.out.printf("\nCircunferência: %.2f%n", c);
        System.out.printf("Volume: %.2f%n", v);
        System.out.printf("PI: %.2f%n", calc.PI);

        sc.close();
    }
}
