package exercicios.professor;

import exercicios.aluno.Aluno;
import exercicios.pessoa.Pessoa;

public class AppProfessor {
    public static void main(String[] args) {
        Aluno aluno = new Aluno();
        aluno.setNome("Ithalo Willian");
        aluno.setIdade(20);
        aluno.setMatricula("2026A123");

        Professor professor = new Professor();
        professor.setNome("Carlos Silva");
        professor.setIdade(40);
        professor.setDisciplina("Matemática");

        Pessoa[] pessoas = new Pessoa[2];
        pessoas[0] = aluno;
        pessoas[1] = professor;

        for (Pessoa p : pessoas) {
            p.apresentar(); // polimorfismo: todos podem se apresentar
        }

        // Métodos específicos
        aluno.estudar();
        professor.ensinar();
    }
}