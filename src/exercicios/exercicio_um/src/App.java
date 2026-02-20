package exercicios.exercicio_um.src;

import java.util.Scanner;

import exercicios.exercicio_um.src.entities.Retangulo;

/*Fazer um programa para ler os valores da largura e altura
de um retângulo. Em seguida, mostrar na tela o valor de
sua área, perímetro e diagonal. Usar uma classe como
mostrado no projeto ao lado. */
public class App {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Retangulo retangulo = new Retangulo();
        System.out.print("Digite a largura do retângulo: ");
        retangulo.largura = sc.nextDouble();
        System.out.print("Digite a altura do retângulo: ");
        retangulo.altura = sc.nextDouble();

        System.out.println(retangulo);

        sc.close();
    }
}
