package exercicio4;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Scanner scanner = new Scanner(System.in);
        double[] notas = new double[3];
        String[] disciplinas = {"Disciplina 1", "Disciplina 2", "Disciplina 3"};

        // Laço para entrada de notas
        for (int i = 0; i < 3; i++) {
            boolean notaValida = false;
            while (!notaValida) {
                System.out.printf("Digite a nota da %s (0 a 10): ", disciplinas[i]);
                if (scanner.hasNextDouble()) {
                    double nota = scanner.nextDouble();
                    if (nota >= 0 && nota <= 10) {
                        notas[i] = nota;
                        notaValida = true;
                    } else {
                        System.out.println("Erro: A nota deve estar entre 0 e 10. Tente novamente.");
                    }
                } else {
                    System.out.println("Erro: Digite um número válido. Tente novamente.");
                    scanner.next(); // Limpa entrada inválida
                }
            }
        }

        // Cálculo da média
        double soma = 0;
        for (double nota : notas) {
            soma += nota;
        }
        double media = soma / 3;

        // Determinação da situação do aluno
        String situacao;
        if (media >= 7.0) {
            situacao = "Aprovado";
        } else if (media >= 5.0) {
            situacao = "Recuperação";
        } else {
            situacao = "Reprovado";
        }

        // Exibição do resultado
        System.out.printf("\nMédia final: %.2f\n", media);
        System.out.println("Situação: " + situacao);

        scanner.close();
    }


}

