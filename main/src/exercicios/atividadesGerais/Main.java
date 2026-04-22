package exercicios.atividadesGerais;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Pessoa ps = new Pessoa();
        Scanner sc = new Scanner(System.in);

        System.out.print("Informe seu nome: ");
        ps.nome = sc.nextLine();
        
        System.out.print("Informe sua idade: ");
        ps.idade = sc.nextInt();

        ps.apresentar();

        sc.close();
    }
}
