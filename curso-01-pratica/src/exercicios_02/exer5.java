package exercicios_02;

public class exer5 {
    public static void main(String[] args) {
        double valorEmDolares = 125.55;
        double cotacao = 4.94;
        double valorEmReais = valorEmDolares * cotacao;

        System.out.printf("Você tem cerca de: %.2f dolares", valorEmReais);
    }
}
