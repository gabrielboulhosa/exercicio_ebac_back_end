package br.com.boulhosa;

import br.com.boulhosa.dao.CursoDao;
import br.com.boulhosa.dao.ICursoDao;
import br.com.boulhosa.domain.Curso;
import org.junit.Assert;
import org.junit.Test;

public class CursoTest {
    private ICursoDao cursoDao;

    public CursoTest() {
        this.cursoDao = new CursoDao();
    }

    @Test
    public void cadastrar(){
        Curso curso = new Curso();
        curso.setCodigo("C002");
        curso.setNome("Curso de Teste");
        curso.setDescricao("Descrição do Curso de Teste");
        Curso curso1 = cursoDao.cadastrar(curso);
        Assert.assertNotNull(curso1.getId());
        Assert.assertNotNull(curso1);

    }
}
