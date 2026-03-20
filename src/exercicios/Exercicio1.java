package exercicios;

import java.util.Scanner;

public class Exercicio1 {

    // Ordena o vetor usando Bubble Sort
    static void bubbleSort(int[] vetor) {
        int n = vetor.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (vetor[j] > vetor[j + 1]) {
                    int aux = vetor[j];
                    vetor[j] = vetor[j + 1];
                    vetor[j + 1] = aux;
                }
            }
        }
    }

    // Conta as vogais de um nome
    static int contarVogais(String nome) {
        int contador = 0;
        String vogais = "aeiouAEIOU";

        for (int i = 0; i < nome.length(); i++) {
            if (vogais.indexOf(nome.charAt(i)) != -1) {
                contador++;
            }
        }
        return contador;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // -------- PARTE 1: Vetor de números --------
        System.out.print("Quantos numeros deseja inserir? ");
        int n = scanner.nextInt();

        int[] vetor = new int[n];

        System.out.println("Digite os " + n + " numeros:");
        for (int i = 0; i < n; i++) {
            System.out.print("  Numero " + (i + 1) + ": ");
            vetor[i] = scanner.nextInt();
        }

        bubbleSort(vetor);

        System.out.print("\nVetor ordenado: ");
        for (int num : vetor) {
            System.out.print(num + " ");
        }
        System.out.println();

        // -------- PARTE 2: Contagem de vogais --------
        scanner.nextLine(); // limpa o buffer após o último nextInt()

        System.out.print("\nDigite um nome: ");
        String nome = scanner.nextLine();

        int vogais = contarVogais(nome);

        System.out.println("O nome \"" + nome + "\" possui " + vogais + " vogal(is).");

        scanner.close();
    }
}
