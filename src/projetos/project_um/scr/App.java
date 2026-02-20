package projetos.project_um.scr;
import java.util.Scanner;

import projetos.project_um.scr.entities.Triangulo;

public class App {
    /*
     * Fazer um programa para ler as medidas dos lados de dois triângulos X e Y
     * (suponha medidas
     * válidas). Em seguida, mostrar o valor das áreas dos dois triângulos e dizer
     * qual dos dois triângulos
     * possui a maior área.
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Triangulo x, y;
        double semiPerimetro;

        x = new Triangulo();
        y = new Triangulo();
        // Solicita os valores do triângulo X
        System.out.println("Digite a medida dos lados do triangulo X: ");
        System.out.print("Lado 1: ");
        x.a = sc.nextDouble();
        System.out.print("Lado 2: ");
        x.b = sc.nextDouble();
        System.out.print("Lado 3: ");
        x.c = sc.nextDouble();
        // Solicita os valores do triângulo F
        System.out.println("Digite a medida dos lados do triangulo Y: ");
        System.out.print("Lado 1: ");
        y.a = sc.nextDouble();
        System.out.print("Lado 2: ");
        y.b = sc.nextDouble();
        System.out.print("Lado 3: ");
        y.c = sc.nextDouble();
        // Cálculos triângulo X
        semiPerimetro = x.semiPerimetro(x.a, x.b, x.c);
        double areaX = x.areaTriangulo(x.a, x.b, x.b, semiPerimetro);
        // Cálculos triângulo Y
        semiPerimetro = y.semiPerimetro(y.a, y.b, y.c);
        double areaY = y.areaTriangulo(y.a, y.b, y.c, semiPerimetro);
        System.out.printf("Área triângulo X: %.2f", areaX);
        System.out.printf("\nÁrea triângulo Y: %.2f", areaY);
        sc.close(); 
    }
}
