package exercicios_03;

import java.util.Scanner;

public class exer01 {
    public static void main(String[] args) {
        Scanner leitura = new Scanner(System.in);

        System.out.print("Informe um numero: ");
        int numero = leitura.nextInt();

        if(numero > 0) {
            System.out.println("O numero informado é positivo");
        } else {
            System.out.println("O numero informado é negativo");
        }
    }
}