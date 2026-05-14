package org.example;

public class Disciplina {
    private int cargaHoraria;
    private String nome;

    public Disciplina(String nome, int cargaHoraria) {
        this.nome = nome;
        this.cargaHoraria = cargaHoraria;
    }

    public String getNome() {
        return nome;
    }
}
