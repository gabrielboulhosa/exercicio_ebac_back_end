package br.com.boulhosa;

import br.com.boulhosa.dao.IMatriculaDao;
import br.com.boulhosa.dao.MatriculaDao;
import br.com.boulhosa.domain.Matricula;
import org.junit.Assert;
import org.junit.Test;

import java.time.Instant;

public class MatriculaTest {
    private IMatriculaDao dao;

    public MatriculaTest() {
        this.dao = new MatriculaDao();
    }

    @Test
    public void cadastrar() {
        Matricula matricula = new Matricula();
        matricula.setCodigo("M001");
        matricula.setDataMatricula(Instant.now());
        matricula.setValor(1000.0);
        matricula.setStatus("Ativa");
        matricula = dao.cadastrar(matricula);
        Assert.assertNotNull(matricula.getId());
        Assert.assertNotNull(matricula);
    }
}
