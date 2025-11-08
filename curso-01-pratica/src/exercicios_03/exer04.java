package exercicios_03;

import java.util.Scanner;

public class exer04 {
    public static void main(String[] args) {
        Scanner leitura = new Scanner(System.in);

        System.out.print("Informe um numero: ");
        int numero = leitura.nextInt();

        for (int i = 1; i <= 10; i++) {
            int resultado = i * numero;
            System.out.printf("%d x %d = %d\n", i, numero, resultado);
        }
    }
}
