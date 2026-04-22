package exercicios.pessoa;

public class Pessoa {
    private String nome;
    private int idade;

    public void setNome(String nome){
        this.nome = nome;
    }
    public String getNome(){
        return nome;
    }

    public void setIdade(int idade){
        this.idade = idade;
    }

    public void apresentar(){
        System.out.printf("Olá, meu nome é %s e tenho %d anos.\n",nome, idade);
    }

    public void fazerAniversario(){
        idade++;
    }
}
