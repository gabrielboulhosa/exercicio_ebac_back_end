package dao;

import domain.Cliente;

import java.util.Collection;

public interface IClienteDao {

    public Boolean cadastrarCliente(Cliente c);

    public void excluir(Long cpf);

    public void alterar(Cliente c);

    public Cliente consultar(Long cpf);

    public Collection<Cliente> buscarTodos();




}
