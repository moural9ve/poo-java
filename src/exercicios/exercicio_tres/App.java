package exercicios.exercicio_tres;

import java.util.Scanner;

import exercicios.exercicio_tres.entities.Aluno;

/*Fazer um programa para ler o nome de um aluno e as três notas que ele obteve nos três trimestres do ano
(primeiro trimestre vale 30 e o segundo e terceiro valem 35 cada). Ao final, mostrar qual a nota final do aluno no
ano. Dizer também se o aluno está aprovado (PASS) ou não (FAILED) e, em caso negativo, quantos pontos faltam
para o aluno obter o mínimo para ser aprovado (que é 60% da nota). Você deve criar uma classe Student para
resolver este problema. */

public class App {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Aluno aluno = new Aluno();
        System.out.print("Nome do aluno: ");
        aluno.nome = sc.nextLine();
        System.out.println("Nota Um: ");
        aluno.notaUm = sc.nextDouble();
        System.out.println("Nota Dois: ");
        aluno.notaDois = sc.nextDouble();
        System.out.println("Nota Três: ");
        aluno.notaTres = sc.nextDouble();

        System.out.println(aluno);
        

        sc.close();
    }
}
