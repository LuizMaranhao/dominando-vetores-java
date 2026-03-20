package exercicios;

import java.util.Scanner;

public class Exercicio2 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Quantos numeros deseja inserir? ");
        int n = scanner.nextInt();

        int[] vetor = new int[n];

        System.out.println("Digite os " + n + " numeros:");
        for (int i = 0; i < n; i++) {
            System.out.print("  Numero " + (i + 1) + ": ");
            vetor[i] = scanner.nextInt();
        }

        // Transforma cada posição do vetor
        for (int i = 0; i < n; i++) {
            if (vetor[i] % 2 == 0) {
                vetor[i] = vetor[i] * 2;           // par: multiplica por 2
            } else {
                vetor[i] = (int) Math.pow(vetor[i], 2); // ímpar: eleva ao quadrado
            }
        }

        // Exibe o resultado
        System.out.print("\nNovo vetor: [");
        for (int i = 0; i < n; i++) {
            System.out.print(vetor[i]);
            if (i < n - 1) System.out.print(", ");
        }
        System.out.println("]");

        scanner.close();
    }
}