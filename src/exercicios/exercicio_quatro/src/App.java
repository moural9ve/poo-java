package exercicios.exercicio_quatro.src;

import java.util.Scanner;

import exercicios.exercicio_quatro.src.util.ConversorDeMoeda;

public class App {
    /*
     * Faça um programa para ler a cotação do dólar, e depois um valor em dólares a
     * ser comprado por
     * uma pessoa em reais. Informar quantos reais a pessoa vai pagar pelos dólares,
     * considerando ainda
     * que a pessoa terá que pagar 6% de IOF sobre o valor em dólar. Criar uma
     * classe CurrencyConverter
     * para ser responsável pelos cálculos.
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ConversorDeMoeda cm = new ConversorDeMoeda();
        System.out.print("\nCotação atual do dólar: ");
        cm.cotacaoDolar = sc.nextDouble();
        System.out.print("\nDigite o valor em dólar que deseja comprar: ");
        cm.valorEmDolar = sc.nextDouble();
        System.out.printf("\nValor total em reais a pagar: %.2f", cm.valorTotal(cm.valorEmDolar, cm.cotacaoDolar));
        sc.close();
    }
}
