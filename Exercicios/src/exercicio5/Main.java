package exercicio5;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.printf("Fala teu nome ai:");
        String nome = sc.nextLine();

        int contadorDeVogais = 0;
        int contadorDeConsoantes = 0;
        String vogais = "aeiou";
        String consoantes = "qwrtypsdfghjklzxcvbnm";


        String nomeLowerCase = nome.toLowerCase();

        for (int i = 0; i < nomeLowerCase.length(); i++) {
            char c = nomeLowerCase.charAt(i);
            if (vogais.indexOf(c) != -1){
                contadorDeVogais++;
            }

        }
        for (int i = 0; i < nomeLowerCase.length(); i++) {
            char c = nomeLowerCase.charAt(i);
            if (consoantes.indexOf(c) != -1){
                contadorDeConsoantes++;
            }

        }

        System.out.println("O número de vogais no teu nome é: " + contadorDeVogais);
        System.out.println("O número de consoantes no teu nome é: " + contadorDeConsoantes);



    }
}
