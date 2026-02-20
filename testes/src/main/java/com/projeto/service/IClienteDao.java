package com.projeto.service;

public interface IClienteDao {
    String salvar();

    String atualizar();

    String deletar();

    String buscar();

    String executarComErro();
}
