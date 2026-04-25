// Questão 2 - Interseção de conjuntos
// Este programa lê dois vetores e exibe os elementos em comum entre eles.

import java.util.Scanner;

public class Questao2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int[] A = new int[n];
        int[] B = new int[n];

        // Leitura do primeiro vetor
        for (int i = 0; i < n; i++) {
            A[i] = sc.nextInt();
        }

        // Leitura do segundo vetor
        for (int i = 0; i < n; i++) {
            B[i] = sc.nextInt();
        }

        System.out.println("Interseção:");

        // Comparação entre os vetores
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (A[i] == B[j]) {
                    System.out.print(A[i] + " ");
                    break;
                }
            }
        }

        sc.close();
    }
}
