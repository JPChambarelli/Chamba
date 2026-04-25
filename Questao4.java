// Questão 4 - Espelhamento de matriz
// Este programa lê uma matriz e imprime ela invertida horizontalmente.

import java.util.Scanner;

public class Questao4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int linhas = sc.nextInt();
        int colunas = sc.nextInt();

        int[][] matriz = new int[linhas][colunas];

        // Leitura da matriz
        for (int i = 0; i < linhas; i++) {
            for (int j = 0; j < colunas; j++) {
                matriz[i][j] = sc.nextInt();
            }
        }

        // Impressão espelhada
        for (int i = 0; i < linhas; i++) {
            for (int j = colunas - 1; j >= 0; j--) {
                System.out.print(matriz[i][j] + " ");
            }
            System.out.println();
        }

        sc.close();
    }
}
