package exercicios.produto;

import java.util.Locale;
import java.util.Scanner;

public class AppProduto {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);
        Produto p1 = new Produto("Vaso", 20.00, 1);
        Produto p2 = new Produto("Lápis", 200000.00);



        System.out.println(p1.getNome() + "\n" + p1.getPreco() + "\n" + p1. quantidade);

        System.out.println(p2.getNome() + "\n" + p2.getPreco());
     

        sc.close();
    }
}
