import dao.ClienteMapDao;
import dao.IClienteDao;
import domain.Cliente;

import javax.swing.*;

public class App {

    private static IClienteDao iClienteDao;
    static String opcao;
    static String dados;

    public static void main(String[] args) {

        iClienteDao = new ClienteMapDao();

        opcao = JOptionPane.showInputDialog("Digite a opção desejada: \n1 - " +
                "Cadastrar cliente \n2 - Consultar cliente \n3 - " +
                "Excluir cliente \n4 - Alterar cliente \n5 - Sair");

        while (!isOpcaoEValida(opcao)) {
            if (opcao.equals("")){
                sair();
            }

            opcao = JOptionPane.showInputDialog("Opção invalida. Digite a opção desejada: \n1 - " +
                    "Cadastrar cliente \n2 - Consultar cliente \n3 - " +
                    "Excluir cliente \n4 - Alterar cliente \n5 - Sair");
        }

        while (isOpcaoEValida(opcao)){
            if (isOpcaoSair(opcao)){
                sair();
            } else if (isCadastro(opcao)) {

                 dados = JOptionPane.showInputDialog("Digite o nome do cliente separados por vírgula: nome, cpf, " +
                        "telefone, endereço, numero, cidade e estado ");
                 cadastrar(dados);

            } else if (isConsultar(opcao)) {
                dados = JOptionPane.showInputDialog("Digite o cpf do cliente para consulta");
                consultar(dados);

            } else if (isExcluirCliente(opcao)) {
                dados = JOptionPane.showInputDialog("Digite o cpf do cliente que deseja excluir");
                excluir(dados);

            } else if (isAlterarCliente(opcao)) {
                dados = JOptionPane.showInputDialog("Digite o cpf do cliente que deseja alterar");
                alterar(dados);
            }

            opcao = JOptionPane.showInputDialog("Opção invalida. Digite a opção desejada: \n1 - " +
                    "Cadastrar cliente \n2 - Consultar cliente \n3 - " +
                    "Excluir cliente \n4 - Alterar cliente \n5 - Sair");
        }

    }

    private static void alterar(String dados) {
        Long cpfLong = Long.parseLong(dados);
        Cliente cliente = iClienteDao.consultar(cpfLong);
        if (cliente != null) {
           String dados2 = JOptionPane.showInputDialog("Digite o nome do cliente separados por vírgula: nome, " +
                    "telefone, endereço, numero, cidade e estado ");

            String[] clienteArray = dados2.split(",");

            if (clienteArray.length != 6){
                JOptionPane.showMessageDialog(null, "Digite todos os valores para o cadastro ");
            } else {
                Cliente cliente2 = new Cliente(clienteArray[0], String.valueOf(cpfLong), clienteArray[1],
                        clienteArray[2], clienteArray[3], clienteArray[4], clienteArray[5]);

                iClienteDao.alterar(cliente2);
                JOptionPane.showMessageDialog(null, "Cliente alterado com sucesso");
            }

        }
    }

    private static boolean isAlterarCliente(String opcao) {
        if (opcao.equals("4")){
            return true;
        }
        return false;
    }

    private static void excluir(String dados) {
        Long cpfLong = Long.parseLong(dados);
        Cliente cliente = iClienteDao.consultar(cpfLong);
        if (cliente != null) {
            iClienteDao.excluir(cpfLong);
            JOptionPane.showMessageDialog(null, " O Cliente: " + cliente.getNome() + " foi excluido com sucesso");
        } else {
            JOptionPane.showMessageDialog(null, "Cliente não encontrado");
        }
    }

    private static boolean isExcluirCliente(String opcao) {
        if (opcao.equals("3")){
            return true;
        }
        return false;
    }

    private static void consultar(String dados) {
        Cliente cliente = iClienteDao.consultar(Long.parseLong(dados));
        if (cliente != null) {
            JOptionPane.showMessageDialog(null, "Cliente encontrado: " + cliente.toString());
        } else {
            JOptionPane.showMessageDialog(null, "Cliente não encontrado");
        }
    }

    private static boolean isConsultar(String opcao) {
        if (opcao.equals("2")){
            return true;
        }
        return false;
    }

    private static void cadastrar(String dados) {
        String[] dadosSeparados = dados.split(",");

        if (dadosSeparados.length != 7){
            JOptionPane.showMessageDialog(null, "Digite todos os valores para o cadastro");
        } else {

            Cliente cliente = new Cliente(dadosSeparados[0], dadosSeparados[1], dadosSeparados[2], dadosSeparados[3],
                    dadosSeparados[4], dadosSeparados[5], dadosSeparados[6]);

            Boolean isCadastrado = iClienteDao.cadastrarCliente(cliente);

            if (isCadastrado){
                JOptionPane.showMessageDialog(null, "Cliente cadastrado com sucesso");
            } else {
                JOptionPane.showMessageDialog(null, "Cliente já cadastrado");
            }
        }



    }

    private static boolean isCadastro(String opcao) {
        if (opcao.equals("1")){
            return true;
        }
        return false;
    }

    private static boolean isOpcaoSair(String opcao) {
        if (opcao.equals("5")){
            return true;
        }
        return false;
    }

    private static void sair() {
        JOptionPane.showMessageDialog(null, "Saindo do sistema...");
        System.exit(0);
    }

    private static boolean isOpcaoEValida(String opcao) {
        if (opcao.equals("1") || opcao.equals("2") || opcao.equals("3") || opcao.equals("4")  || opcao.equals("5")) {
            return true;
        }
        return false;
    }


}