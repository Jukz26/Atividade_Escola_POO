package org.example;

import java.util.ArrayList;

public class Aluno extends Pessoa {
    private int matricula;
    private Disciplina[]disciplinas;


    public Aluno(String nome, int idade){
        super(nome, idade);
    }

    public Aluno (String nome, int idade,int matricula){
        super(nome, idade); //super palavra chave usada para referenciar a Superclasse
        this.matricula = matricula;

    }

    @Override
    public void exibirInformacoes() {
        super.exibirInformacoes();
    }

}
