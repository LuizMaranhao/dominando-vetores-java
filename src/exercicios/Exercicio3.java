package exercicios;

import java.util.Scanner;

public class Exercicio3 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite um nome: ");
        String nome = scanner.nextLine();

        // Converte a String para um vetor de char
        char[] vetor = nome.toCharArray();
        int n = vetor.length;

        // Inverte o vetor trocando as pontas até o meio
        for (int i = 0; i < n / 2; i++) {
            char aux = vetor[i];
            vetor[i] = vetor[n - 1 - i];
            vetor[n - 1 - i] = aux;
        }

        // Converte o vetor de volta para String e exibe
        String nomeInvertido = new String(vetor);
        System.out.println("Nome invertido: " + nomeInvertido);

        scanner.close();
    }
}
