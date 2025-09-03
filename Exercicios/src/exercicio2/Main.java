package exercicio2;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        boolean sair = false;


        do {
            System.out.println("Fale sua idade");
            int idade = sc.nextInt();
            if (idade >18) {
                if (idade < 18) {
                    System.out.println("Não pode entrar amigão");
                } else {
                    System.out.println("Pode entrar amigao");
                    break;

                }

            } else {
                System.out.println("fale um numero positivo");


            }


        } while (sair = true);


    }

}

