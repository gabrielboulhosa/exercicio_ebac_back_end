package com.projeto;

import java.util.Scanner;

public class App {

    private static String[] dadosArray;

    private static String opcao;

    private static String dados;

    public static void main(String[] args) {

        SexosDao sexosDao = new SexosDao();

        Scanner scanner = new Scanner(System.in);
        System.out.println("Digite 1 para adicionar um sexo ou 2 para imprimir os sexos ou 3 para sair:");
        opcao = scanner.nextLine();

        while (!isValido(opcao)) {
            System.out.println(
                    "Opção inválida. Digite 1 para adicionar um sexo ou 2 para imprimir os sexos ou 3 para sair:");
            opcao = scanner.nextLine();
        }

        while (isValido(opcao)) {

            if (isCadastrar(opcao)) {

                Scanner cadastroScanner = new Scanner(System.in);
                System.out
                        .println("Digite separado por vírgula o nome, idade e sexo (Masculino ou Feminino) da pessoa:");
                dados = cadastroScanner.nextLine();

                dadosArray = dados.split(",");
                if (dadosArray.length == 3) {
                    Sexos sexos = new Sexos(dadosArray[0], Integer.parseInt(dadosArray[1]), dadosArray[2]);
                    sexosDao.adicionar(sexos);

                }
            } else if (isImprimir(opcao)) {
                if (dadosArray != null && dadosArray.length == 3) {
                    sexosDao.imprimir();
                } else {
                    System.out.println("Nenhum sexo cadastrado para imprimir.");
                }
            } else if (isSair(opcao)) {
                System.out.println("Saindo do programa...");
                break;
            }

            Scanner cadastroScanner2 = new Scanner(System.in);
            System.out
                    .println("Digite 1 para adicionar um sexo ou 2 para imprimir os sexos ou 3 para sair:");
            opcao = cadastroScanner2.nextLine();

        }
    }

    private static boolean isSair(String opcao) {
        if (opcao.equals("3")) {
            return true;
        }
        return false;
    }

    private static boolean isImprimir(String opcao) {
        if (opcao.equals("2")) {
            return true;
        }
        return false;
    }

    private static boolean isCadastrar(String opcao) {
        if (opcao.equals("1")) {
            return true;
        }
        return false;
    }

    private static boolean isValido(String opcao) {
        if (opcao.equals("1") || opcao.equals("2") || opcao.equals("3")) {
            return true;
        }
        return false;
    }
}
