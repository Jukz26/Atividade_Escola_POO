package org.example;

public class Professor extends Pessoa {
    private String especializacao;

    //Construtor 1
    public Professor(String nome) {
        super(nome);
    }
    //Construtor 2 sobrecarregado
    public Professor (String nome, String especializacao){
        super(nome);
        this.especializacao = especializacao;
    }
}
    