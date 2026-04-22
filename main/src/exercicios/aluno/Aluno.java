package exercicios.aluno;

import exercicios.pessoa.Pessoa;

public class Aluno extends Pessoa{
    private String matricula;

    public void setMatricula(String matricula){
        this.matricula = matricula;
    }

    public String getMatricula(){
        return matricula;
    }

    public void estudar(){
        System.out.println(getNome() + " está estudando.");
    }
}
