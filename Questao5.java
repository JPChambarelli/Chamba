// Questão 5 - Temperaturas
// Este programa lê valores de um arquivo e calcula estatísticas.

import java.io.File;
import java.util.Scanner;

public class Questao5 {
    public static void main(String[] args) throws Exception {

        File arquivo = new File("temperat.txt");
        Scanner sc = new Scanner(arquivo);

        double soma = 0;
        double min = Double.MAX_VALUE;
        double max = Double.MIN_VALUE;
        int count = 0;

        double[] temp = new double[200];

        // Leitura do arquivo
        while (sc.hasNext()) {
            double t = sc.nextDouble();
            temp[count] = t;

            soma += t;
            if (t < min) min = t;
            if (t > max) max = t;

            count++;
        }

        double media = soma / count;

        int abaixo = 0, acima = 0;

        // Comparação com a média
        for (int i = 0; i < count; i++) {
            if (temp[i] < media) abaixo++;
            if (temp[i] > media) acima++;
        }

        System.out.println("Menor: " + min);
        System.out.println("Maior: " + max);
        System.out.println("Media: " + media);
        System.out.println("Abaixo da media: " + abaixo);
        System.out.println("Acima da media: " + acima);

        sc.close();
    }
}
