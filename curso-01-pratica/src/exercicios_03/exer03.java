package exercicios_03;

import java.util.Scanner;

public class exer03 {
    public static void main(String[] args) {
        Scanner leitura = new Scanner(System.in);

        System.out.print(
                """
                =========== OPÇÕES ===========
                
                1 - CALCULAR AREA DO TRIÂNGULO
                2 - CALCULAR AREA DO CIRCULO 
                
                Escolha:
                """
        );
        int escolha = leitura.nextInt();

        if (escolha == 1){
            System.out.print("Informe a base do triângulo: ");
            double base = leitura.nextDouble();
            System.out.print("Informe a altura do triângulo: ");
            double altura = leitura.nextDouble();

            double areaTriangulo = (base * altura) / 2;

            System.out.printf("A àrea do triângulo é: %.2f", areaTriangulo);
        } else if ( escolha == 2) {
            System.out.print("Informe o raio do circulo: ");
            double raio = leitura.nextDouble();

            double areaCirculo = Math.PI * Math.pow(raio, 2);

            System.out.printf("A àrea do circulo é: %.2f", areaCirculo);
        }
    }
}
