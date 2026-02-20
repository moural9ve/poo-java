package exercicios.exercicio_dois.src;

import java.util.Scanner;

import exercicios.exercicio_dois.src.entities.Funcionario;

/*Fazer um programa para ler os dados de um funcionário (nome, salário bruto e imposto). Em
seguida, mostrar os dados do funcionário (nome e salário líquido). Em seguida, aumentar o
salário do funcionário com base em uma porcentagem dada (somente o salário bruto é
afetado pela porcentagem) e mostrar novamente os dados do funcionário. Use a classe
projetada abaixo.
 */
public class App {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double porcentagem;
        Funcionario funcionario = new Funcionario();
        System.out.print("Digite o nome do funcionário: ");
        funcionario.nome = sc.nextLine();
        System.out.print("Digite o salário bruto do funcionário: ");
        funcionario.salarioBruto = sc.nextDouble();
        System.out.print("Digite a taxa do salário: ");
        funcionario.taxa = sc.nextDouble();

        System.out.println("Funcionário: "+funcionario);

        System.out.println("Qual a porcentagem de aumento salarial?");
        porcentagem = sc.nextDouble();
        funcionario.salarioBruto = funcionario.AumentoSalarial(porcentagem, funcionario.salarioBruto);

        System.out.println("Informações do funcinário atualizadas: "+ funcionario);


        sc.close();
    }

}
