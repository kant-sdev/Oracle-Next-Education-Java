package exercicios_03;

import java.util.Scanner;

public class exer06 {
    public static void main(String[] args) {
        Scanner leitura  = new Scanner(System.in);

        System.out.print("Informe um numero: ");
        int num = leitura.nextInt();
        int fatorial = 1;

        for (int i = 1; i < num; i++) {
            fatorial *= i;
        }

        System.out.println("fatorial de " + num + " é " + fatorial);
    }
}
