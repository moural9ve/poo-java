package exercicios.exercicio_cinco.src;

import java.util.Scanner;

import exercicios.exercicio_cinco.src.entities.Conta;

public class App {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("\nDigite o número da conta: ");
        int numeroDaConta = sc.nextInt();
        System.out.print("Digite o nome do titular: ");
        String nomeDoTitular = sc.nextLine();
        sc.nextLine();
        Conta conta = new Conta(numeroDaConta, nomeDoTitular);
        System.out.print("\nDeseja fazer um depósito inicial? (S/N) ");
        System.out.print("\nEscolha uma opção: ");
        String opcao = sc.nextLine().toUpperCase();
        
        if (opcao.equals("S")) {
            System.out.print("\nDigite o valor do depósito inicial: ");
            double deposito = sc.nextDouble();
            conta.Deposito(deposito);
            System.out.println("Informações da Conta: ");
            System.out.printf("\nNúmero da conta: %d\nNome do titular: %s\nSaldo: %.2f", conta.getNumeroDaConta(),
                    conta.getNomeDoTitular(), conta.getSaldoDaConta());
        } else {
            System.out.println("\nInformações da Conta: ");
            System.out.printf("Número da conta: %d\nNome do titular: %s\nSaldo: %.2f", conta.getNumeroDaConta(),
                    conta.getNomeDoTitular(), conta.getSaldoDaConta());
        }

        System.out.print("\nDigite o valor do depósito: ");
        double deposito = sc.nextDouble();
        conta.Deposito(deposito);
        System.out.println("Informações da Conta: ");
        System.out.printf("\nNúmero da conta: %d\nNome do titular: %s\nSaldo: %.2f", conta.getNumeroDaConta(),
                conta.getNomeDoTitular(), conta.getSaldoDaConta());

        System.out.print("\nDigite o valor do depósito: ");
        double saque = sc.nextDouble();
        conta.Saque(saque);
        System.out.println("Informações da Conta: ");
        System.out.printf("\nNúmero da conta: %d\nNome do titular: %s\nSaldo: %.2f", conta.getNumeroDaConta(),
                conta.getNomeDoTitular(), conta.getSaldoDaConta());

        sc.close();
    }
}
