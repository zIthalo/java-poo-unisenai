package projetodolivro;

import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Matricula mt = new Matricula("Xandão", "POO");
        Scanner sc = new Scanner(System.in);

        mt.setPrimeiraNota(10);
        mt.setSegundaNota(20);
        mt.setTerceiraNota(30);

        mt.imprimirInfo();
        System.out.println();
        double mediaComPesos = mt.calcularMediaComPesos(2, 3, 5);

        System.out.println("Média com pesos: " + mediaComPesos);

        sc.close();
    }
}
