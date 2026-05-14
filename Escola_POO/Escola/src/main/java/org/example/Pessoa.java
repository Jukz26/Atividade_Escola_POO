package org.example;

public class Pessoa {
    // Atributos sendo declarados

    private String nome;
    private int idade;

// Primeiro construtor

    public Pessoa (String nome) {
        this.nome = nome;
    }
    // Segundo construtor
    public Pessoa (String nome, int idade) {
        this.nome = nome;
        this.idade = idade;
    }

    public Pessoa() {
    }
    //Métodod
    public void exibirInformacoes () {
    }
}

