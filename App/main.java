package com.sgp.App;

import java.util.Scanner;
import com.sgp.modelos.Produto;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        Produto produto = new Produto("Caderno", 10.0, 1);

        int opcao;

        do {

            imprimirMenu();

            opcao = recebeOp(scanner);

            switch (opcao) {

                case 1:
                    System.out.println(produto.toString());
                    break;

                case 2:
                    alterarNome(produto, scanner);
                    break;

                case 3:
                    alterarPreco(produto, scanner);
                    break;

                case 4:
                    alterarQuantidade(produto, scanner);
                    break;

                case 5:
                    produto.exibirProduto();
                    break;

                case 0:
                    System.out.println("Programa finalizado!");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }

        } while (opcao != 0);

        scanner.close();
    }

    public static void imprimirMenu() {
        System.out.println("\n=== Menu de Produtos ===");
        System.out.println("1 - Mostrar dados do produto");
        System.out.println("2 - Alterar nome do produto");
        System.out.println("3 - Alterar preço");
        System.out.println("4 - Alterar quantidade");
        System.out.println("5 - Exibir produto formatado");
        System.out.println("0 - Sair");
        System.out.print("Escolha uma opção: ");
    }

    public static int recebeOp(Scanner scanner) {

        int opcao;

        try {
            opcao = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Digite um número válido!");
            opcao = -1;
        }

        return opcao;
    }

    public static void alterarNome(Produto produto, Scanner scanner) {

        System.out.print("Digite o novo nome do produto: ");
        String novoNome = scanner.nextLine();

        produto.setNomeProduto(novoNome);

        System.out.println("Nome alterado com sucesso!");
    }

    public static void alterarPreco(Produto produto, Scanner scanner) {

        System.out.print("Digite o novo preço: ");

        try {

            double novoPreco = Double.parseDouble(scanner.nextLine());

            produto.setPreco(novoPreco);

            System.out.println("Preço alterado com sucesso!");

        } catch (NumberFormatException e) {

            System.out.println("Digite um valor válido!");

        }
    }

    public static void alterarQuantidade(Produto produto, Scanner scanner) {

        System.out.print("Digite a nova quantidade: ");

        try {

            int novaQuantidade = Integer.parseInt(scanner.nextLine());

            produto.setQuantidade(novaQuantidade);

            System.out.println("Quantidade alterada com sucesso!");

        } catch (NumberFormatException e) {

            System.out.println("Digite um número válido!");

        }
    }
}