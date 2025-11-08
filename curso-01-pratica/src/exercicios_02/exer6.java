package exercicios_02;

public class exer6 {
    public static void main(String[] args) {
        double precoOriginal = 127.90;
        int desconto = 10;
        double precoDesconto = (precoOriginal * desconto) / 100;

        double precoComDesconto = precoOriginal - precoDesconto;
        System.out.printf("O produto com %d de desconto fica no valor de %.2f", desconto, precoComDesconto);
    }
}
