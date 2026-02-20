package com.projeto.service;

public class ClienteService {

    private IClienteDao clienteDao;

    public ClienteService(IClienteDao clienteDao) {
        this.clienteDao = clienteDao;
    }

    public String executar() {
        clienteDao.salvar();
        clienteDao.atualizar();
        clienteDao.deletar();
        clienteDao.buscar();
        return "Operações executadas com sucesso";
    }
}
