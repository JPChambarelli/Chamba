// Questão 3 - Caixa eletrônico
// Este programa decompõe um valor inteiro em notas disponíveis.

import java.util.Scanner;

public class Questao3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int valor = sc.nextInt();

        // Cálculo das notas
        int n100 = valor / 100; valor %= 100;
        int n50 = valor / 50; valor %= 50;
        int n20 = valor / 20; valor %= 20;
        int n10 = valor / 10; valor %= 10;
        int n5 = valor / 5; valor %= 5;
        int n2 = valor / 2; valor %= 2;
        int n1 = valor;

        // Exibição
        System.out.println(n100 + " nota(s) de 100");
        System.out.println(n50 + " nota(s) de 50");
        System.out.println(n20 + " nota(s) de 20");
        System.out.println(n10 + " nota(s) de 10");
        System.out.println(n5 + " nota(s) de 5");
        System.out.println(n2 + " nota(s) de 2");
        System.out.println(n1 + " nota(s) de 1");

        sc.close();
    }
}
