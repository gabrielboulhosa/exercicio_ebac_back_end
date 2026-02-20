package com.projeto;

import org.junit.Assert;
import org.junit.Test;

import com.projeto.dao.ClienteDao;
import com.projeto.dao.ClienteDaoMock;
import com.projeto.service.ClienteService;
import com.projeto.service.IClienteDao;

public class TestProjeto {

    @Test
    public void testSalvar() {
        IClienteDao clienteDao = new ClienteDao();
        ClienteDaoMock clienteDaoMock = new ClienteDaoMock();
        ClienteService clienteService = new ClienteService(clienteDaoMock);
        String resultado = clienteDao.salvar();
        Assert.assertEquals("Salvar cliente", resultado);

        // teste Atualizar

        String resultado2 = clienteDao.atualizar();
        Assert.assertEquals("Atualizar cliente", resultado2);

        // teste Deletar

        String resultado3 = clienteDao.deletar();
        Assert.assertEquals("Deletar cliente", resultado3);

        // teste Buscar

        String resultado4 = clienteDao.buscar();
        Assert.assertEquals("Buscar cliente", resultado4);

        // teste Executar com erro

        String resultado5 = clienteService.executar();
        Assert.assertEquals("Operações executadas com sucesso", resultado5);
    }
}
