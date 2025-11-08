package exercicios_03;

import java.util.Scanner;

public class exer02 {
    public static void main(String[] args) {
        Scanner leitura = new Scanner(System.in);

        System.out.print("Informe o 1° número: ");
        int num1 = leitura.nextInt();

        System.out.print("Informe o 2° número: ");
        int num2 = leitura.nextInt();

        if (num1 > num2) {
            System.out.printf("O %d é maior que %d.%n", num1, num2);
        } else if (num2 > num1) {
            System.out.printf("O %d é maior que %d.%n", num2, num1);
        } else {
            System.out.println("Os números são iguais.");
        }

        leitura.close();
    }
}
