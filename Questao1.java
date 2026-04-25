// Questão 1 - Sequência de Collatz
// Este programa lê um número inteiro e aplica a sequência de Collatz
// até chegar ao valor 1, exibindo cada etapa.

import java.util.Scanner;

public class Questao1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Leitura do valor inicial
        int x = sc.nextInt();

        // Loop até o valor chegar a 1
        while (x != 1) {
            if (x % 2 == 0) {
                // Se for par, divide por 2
                x = x / 2;
            } else {
                // Se for ímpar, multiplica por 3 e soma 1
                x = 3 * x + 1;
            }

            // Exibe o valor atual da sequência
            System.out.print(x);
            if (x != 1) {
                System.out.print(" -> ");
            }
        }

        sc.close();
    }
}
