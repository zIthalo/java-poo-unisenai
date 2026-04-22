package exercicios.professor;

import exercicios.pessoa.Pessoa;

public class Professor extends Pessoa{
    private String disciplina;

    public void setDisciplina(String disciplina){
        this.disciplina = disciplina;
    }

    public String getDisciplina(){
        return disciplina;
    }

    public void ensinar(){
        System.out.println(getNome() + " está ensinando " + getDisciplina());
    }
}
