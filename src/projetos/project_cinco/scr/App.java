package projetos.project_cinco.scr;
import java.util.Scanner;

import projetos.project_cinco.scr.entities.Product;

public class App {
    /*
     * Fazer um programa para ler os dados de um produto em estoque (nome, preço e
     * quantidade no estoque). Em seguida:
     * • Mostrar os dados do produto (nome, preço, quantidade no estoque, valor
     * total no
     * estoque)
     * • Realizar uma entrada no estoque e mostrar novamente os dados do produto
     * • Realizar uma saída no estoque e mostrar novamente os dados do produto
     * 
     * Projeto criado com diagrama UML
     */
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        int opcao = 0;

        System.out.print("Digite o nome do produto: ");
        String name = sc.nextLine();
        System.out.print("Digite o preço do produto: ");
        double price = sc.nextDouble();
        System.out.print("Digite a quantidade em estoque: ");
        int quantity = sc.nextInt();
        Product produto = new Product(name, price, quantity);

        System.out.println("Informações do produto: "+produto.toString());
        while (opcao != 3) {
            System.out.println("\n===MENU===");
            System.out.println("1. Adicionar produto no estoque");
            System.out.println("2. Remover produto do estoque");
            System.out.println("3. Sair");
            System.out.print("Selecione uma opção: ");
            opcao = sc.nextInt();
            switch (opcao) {
                case 1:
                    System.out.print("Digite a quantidade que deseja adicionar no estoque: ");
                    int addProduct = sc.nextInt();
                    produto.addProducts(addProduct);
                    System.out.println("Informações do produto atualizadas: "+produto.toString());
                    break;
                case 2:
                    System.out.print("Digite a quantidade que deseja remover do estoque: ");
                    int removeProduct = sc.nextInt();
                    produto.removeProducts(removeProduct);
                    System.out.println("Informações do produto atualizadas: "+ produto.toString());
                    break;
                case 3:
                    break;
                default:
                    break;
            }
        }

        sc.close();
    }
}
