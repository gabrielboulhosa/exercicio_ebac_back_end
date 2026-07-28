package dao;

import domain.Cliente;

import java.util.*;

public class ClienteMapDao implements IClienteDao{

    private Map<Long, Cliente> map;

    public ClienteMapDao() {
        this.map = new HashMap<>();
    }

    @Override
    public Boolean cadastrarCliente(Cliente c) {
        if (this.map.containsKey(c.getCpf())) {
            return false;
        }
        this.map.put(c.getCpf(), c);
        return true;
    }

    @Override
    public void excluir(Long cpf) {
        Cliente clienteCadastrado = this.map.get(cpf);
        if (clienteCadastrado != null) {
            this.map.remove(clienteCadastrado.getCpf(), clienteCadastrado);
        }
    }

    @Override
    public void alterar(Cliente c) {
        Cliente clienteCadastrado = this.map.get(c.getCpf());

        if (clienteCadastrado != null){
            clienteCadastrado.setNome(c.getNome());
            clienteCadastrado.setCpf(c.getCpf());
            clienteCadastrado.setTelefone(c.getTelefone());
            clienteCadastrado.setEndereco(c.getEndereco());
            clienteCadastrado.setNumero(c.getNumero());
            clienteCadastrado.setCidade(c.getCidade());
            clienteCadastrado.setEstado(c.getEstado());

        }
    }

    @Override
    public Cliente consultar(Long cpf) {
        return this.map.get(cpf);
    }

    @Override
    public Collection<Cliente> buscarTodos() {
        return this.map.values();
    }
}
