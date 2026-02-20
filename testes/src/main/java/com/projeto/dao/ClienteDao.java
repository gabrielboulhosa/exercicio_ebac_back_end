package com.projeto.dao;

import com.projeto.service.IClienteDao;

public class ClienteDao implements IClienteDao {
    @Override
    public String salvar() {
        return "Salvar cliente";
    }

    @Override
    public String atualizar() {
        return "Atualizar cliente";
    }

    @Override
    public String deletar() {
        return "Deletar cliente";
    }

    @Override
    public String buscar() {
        return "Buscar cliente";
    }

    @Override
    public String executarComErro() {
        throw new RuntimeException("Erro ao executar operação");
        return "Executar com erro";
    }

}
