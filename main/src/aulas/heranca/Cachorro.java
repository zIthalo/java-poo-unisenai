package aulas.heranca;

public class Cachorro extends Animal{

    public int idade;

    // Construtor da classe Cachorro
    public Cachorro(String nome, int idade){
        super(nome);
        this.idade = idade;
    }

    public void latir(){
        System.out.println("AuAu!");
    }
    
    public void andar(){
        System.out.println("Andando!!!");
    }


}
