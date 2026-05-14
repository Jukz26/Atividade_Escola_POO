package org.example;

public class Escola {

    private String nome;

    private Curso[] cursos;
    private Professor[] professores;

    private int quantidadeCursos;
    private int quantidadeProfessores;

    public Escola(String nome) {

        this.nome = nome;

        cursos = new Curso[20];
        professores = new Professor[20];

        quantidadeCursos = 0;
        quantidadeProfessores = 0;
    }

    public void adicionarCurso(Curso curso) {

        cursos[quantidadeCursos] = curso;
        quantidadeCursos++;
    }

    public void adicionarProfessor(Professor professor) {

        professores[quantidadeProfessores] = professor;
        quantidadeProfessores++;
    }

    public void exibirEscola() {

        System.out.println("Escola: " + nome);

        System.out.println("\nCursos Oferecidos:");
        for (int i = 0; i < quantidadeCursos; i++) {

            System.out.println(cursos[i]);
        }

        System.out.println("\nProfessores Registrados:");
        for (int i = 0; i < quantidadeProfessores; i++) {

            professores[i].exibirInformacoes();
        }
    }
}