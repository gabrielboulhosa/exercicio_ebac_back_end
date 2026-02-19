package com.projeto;

import java.util.ArrayList;
import java.util.List;

public class SexosDao implements ISexosDao {

    List<Sexos> sexoMasculino = new ArrayList<>();
    List<Sexos> sexoFeminino = new ArrayList<>();

    @Override
    public void adicionar(Sexos sexo) {

        if (sexo.getSexo().equalsIgnoreCase("Masculino")) {
            sexoMasculino.add(sexo);
        } else if (sexo.getSexo().equalsIgnoreCase("Feminino")) {
            sexoFeminino.add(sexo);
        }

    }

    @Override
    public void imprimir() {

        System.out.println("Lista de usuarios cadastrados:");

        System.out.println("Sexo Masculino:");
        for (Sexos sexos : sexoMasculino) {
            System.out.println(sexos.toString());
        }

        System.out.println("\nSexo Feminino:");
        for (Sexos sexos : sexoFeminino) {
            System.out.println(sexos.toString());
        }

    }

}
