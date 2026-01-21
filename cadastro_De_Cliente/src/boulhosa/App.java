package boulhosa;

import javax.swing.JOptionPane;

import boulhosa.damain.Cliente;
import boulhosa.dao.ClienteMapDAO;
import boulhosa.dao.IClienteDAO;

public class App {

    private static IClienteDAO clienteDAO;

    public static void main(String[] args) {
        clienteDAO = new ClienteMapDAO();

        String opcao = JOptionPane.showInputDialog(null,
                "DIGITE 1 - Cadastrar Cliente, 2 - Consultar Cliente, 3 - Excluir Cliente, 4- Alterar Cliente, 5 - Sair",
                "Cadastro de Clientes", JOptionPane.INFORMATION_MESSAGE);

        while (!isOpcaoInvalida(opcao)) {
            if (opcao.equals("")) {
                sair();
            }

            opcao = JOptionPane.showInputDialog(null,
                    "OPÇÂO INVALIDA  DIGITE 1 - Cadastrar Cliente, 2 - Consultar Cliente, 3 - Excluir Cliente, 4- Alterar Cliente, 5 - Sair",
                    "Cadastro de Clientes", JOptionPane.INFORMATION_MESSAGE);
        }

        while (isOpcaoInvalida(opcao)) {
            if (isOpcaoSair(opcao)) {
                sair();
            } else if (isCadastro(opcao)) {
                String dados = JOptionPane.showInputDialog(null,
                        "Digite os dados do cliente no formato: nome, cpf, telefone, endereco, numero, cidade, estado",
                        "Cadastro de Clientes", JOptionPane.INFORMATION_MESSAGE);

                cadastrar(dados);
            } else if (isConsultar(opcao)) {
                String dados = JOptionPane.showInputDialog(null,
                        "Digite o cpf: ",
                        "consultar", JOptionPane.INFORMATION_MESSAGE);

                consultar(dados);
            } else if (isAlterar(opcao)) {
                String dados = JOptionPane.showInputDialog(null,
                        "Digite os dados do cliente no formato: nome, cpf, telefone, endereco, numero, cidade, estado",
                        "Alterar Cliente", JOptionPane.INFORMATION_MESSAGE);

                alterar(dados);
            }

            opcao = JOptionPane.showInputDialog(null,
                    "DIGITE 1 - Cadastrar Cliente, 2 - Consultar Cliente, 3 - Excluir Cliente, 4- Alterar Cliente, 5 - Sair",
                    "Cadastro de Clientes", JOptionPane.INFORMATION_MESSAGE);
        }

        while (isOpcaoInvalida(opcao)) {
            if (opcao.equals("")) {
                sair();
            }
        }

    }

    private static void consultar(String dados) {
        Cliente cliente = clienteDAO.consultar(Long.parseLong(dados));
        if (cliente != null) {

            JOptionPane.showMessageDialog(null,
                    "Cliente Encontrado: " + cliente.toString(),
                    "Cadastro de Clientes", JOptionPane.INFORMATION_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(null,
                    "Cliente não encontrado!",
                    "Cadastro de Clientes", JOptionPane.INFORMATION_MESSAGE);

        }
    }

    private static void alterar(String dados) {
        String[] dadosSeparados = dados.split(",");
        Cliente cliente = new Cliente(dadosSeparados[0], dadosSeparados[1], dadosSeparados[2], dadosSeparados[3],
                dadosSeparados[4], dadosSeparados[5], dadosSeparados[6]);

        Cliente clienteExistente = clienteDAO.consultar(cliente.getCpf());
        if (clienteExistente != null) {
            clienteDAO.alterar(cliente);
            JOptionPane.showMessageDialog(null,
                    "Cliente alterado com sucesso!",
                    "Cadastro de Clientes", JOptionPane.INFORMATION_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(null,
                    "Cliente não encontrado!",
                    "Cadastro de Clientes", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    private static boolean isConsultar(String opcao) {
        if (opcao.equals("2")) {
            return true;
        } else {
            return false;
        }
    }

    private static boolean isAlterar(String opcao) {
        if (opcao.equals("4")) {
            return true;
        } else {
            return false;
        }
    }

    private static void cadastrar(String dados) {
        String[] dadosSeparados = dados.split(",");
        Cliente cliente = new Cliente(dadosSeparados[0], dadosSeparados[1], dadosSeparados[2], dadosSeparados[3],
                dadosSeparados[4], dadosSeparados[5], dadosSeparados[6]);
        Boolean isCadastrado = clienteDAO.cadastrar(cliente);

        if (isCadastrado) {
            JOptionPane.showMessageDialog(null,
                    "Cliente cadastrado com sucesso!",
                    "Cadastro de Clientes", JOptionPane.INFORMATION_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(null,
                    "Cliente já cadastrado!",
                    "Cadastro de Clientes", JOptionPane.INFORMATION_MESSAGE);

        }
    }

    private static boolean isCadastro(String opcao) {
        if (opcao.equals("1")) {
            return true;
        } else {
            return false;
        }
    }

    private static boolean isOpcaoSair(String opcao) {
        if (opcao.equals("5")) {
            return true;
        } else {
            return false;
        }
    }

    private static void sair() {
        JOptionPane.showMessageDialog(null,
                "Até logo!",
                "Sair", JOptionPane.INFORMATION_MESSAGE);
        System.exit(0);
    }

    private static boolean isOpcaoInvalida(String opcao) {
        if (opcao.equals("1") || opcao.equals("2") || opcao.equals("3") || opcao.equals("4") || opcao.equals("5")) {
            return true;
        } else {
            return false;

        }
    }

    private static boolean isOpcaoCadastro(String opcao) {
        if (opcao.equals("1")) {
            return true;
        }
        return false;
    }
}
