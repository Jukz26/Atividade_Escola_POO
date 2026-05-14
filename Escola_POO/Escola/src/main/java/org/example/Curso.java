package org.example;

public class Curso {

    private String nome;
    private Aluno[] alunos;
    private Disciplina[] disciplinas;

    private int quantidadeAlunos;
    private int quantidadeDisciplinas;

    public Curso(String nome) {

        this.nome = nome;

        alunos = new Aluno[50];
        disciplinas = new Disciplina[20];

        quantidadeAlunos = 0;
        quantidadeDisciplinas = 0;
    }

    public void matricularAluno(Aluno aluno) {

        alunos[quantidadeAlunos] = aluno;
        quantidadeAlunos++;
    }

    public void adicionarDisciplina(Disciplina disciplina) {

        disciplinas[quantidadeDisciplinas] = disciplina;
        quantidadeDisciplinas++;
    }

    public void exibirIformacoes() {

        System.out.println("Curso: " + nome);

        System.out.println("\nAlunos:");
        for (int i = 0; i < quantidadeAlunos; i++) {

            alunos[i].exibirInformacoes();
        }

        System.out.println("\nDisciplinas:");
        for (int i = 0; i < quantidadeDisciplinas; i++) {

            System.out.println(disciplinas[i].getNome());
        }
    }
}