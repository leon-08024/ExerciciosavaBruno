package exercicio3;

import java.util.Scanner;

import static java.lang.Thread.sleep;

public class Main {


    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);


        System.out.println("Quantos segundos você quer esperar");
        int segu = sc.nextInt();

        for (int i = segu; i >= 0; i--) {

            System.out.println(i+"....");
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }

        }

    }
}
