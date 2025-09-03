package exercicio1;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Fale um Numero Intero");
        int a = sc.nextInt();


        System.out.println("Fale outro um Numero Inteiro");
        int b = sc.nextInt();

        System.out.println("Fale a Operação + , - , / , *");
        String op = sc.nextLine();


        switch (op) {
            case "+":
                int s_1 = a + b;
                System.out.printf("resultado: " + s_1);
                break;

            case "-":
                int s_2 = a - b;
                System.out.printf("resultado: " + s_2);
                break;

            case "/":
                int s_3 = a / b;
                System.out.printf("resultado: " + s_3);
                break;

            case "*":
                int s_4 = a * b;
                System.out.printf("resultado: " + s_4);
                break;

        }
    }
}
