package exercicios_03;

import java.util.Scanner;

public class exer05 {
    public static void main(String[] args) {
        Scanner leitura = new Scanner(System.in);

        System.out.print("Informe um numero: ");
        int num = leitura.nextInt();

        if(num % 2 == 0 ) {
            System.out.printf("O numero %d é par", num);
        } else {
            System.out.printf("O numero %d é impar", num);
        }
    }
}
