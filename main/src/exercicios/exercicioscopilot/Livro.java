package exercicios.exercicioscopilot;

public class Livro {
    public String titulo;
    public String autor;
    public double preco;
    public int quantidade;

    public Livro(String titulo, String autor, double preco, int quantidade){
        this.titulo = titulo;
        this.autor = autor;
        this.preco = preco;
        this.quantidade = quantidade;
    }

    public Livro(String titulo, String autor){
        this.titulo = titulo;
        this.autor = autor;
    }

    public void exibirResultado(){
        System.out.println();
        System.out.println("Título: " + titulo);
        System.out.println("Autor: " + autor);
        System.out.println("Preco: " + preco);
        System.out.println("Quantidade: " + quantidade);
        System.out.println();
    }
}
/*

Crie uma classe chamada Livro que deve ter os seguintes atributos:

titulo (String)

autor (String)

preco (double)

quantidade (int)

Regras:
Crie um construtor obrigatório que receba todos os atributos como parâmetros.

Crie um segundo construtor que receba apenas titulo e autor, e defina preco = 0.0 e quantidade = 0 como valores padrão.

Crie um método exibirInfo() que imprima os dados do livro.

No método main, crie dois objetos:

Um usando o construtor completo.

Outro usando o construtor reduzido.

Exiba as informações dos dois objetos.



*/