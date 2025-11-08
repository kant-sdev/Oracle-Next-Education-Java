import java.util.Scanner;

public class Leitura {
    public static void main(String[] args) {
        Scanner leitura = new Scanner(System.in);

        System.out.println("Digite seu filme favorito: ");
        String filme = leitura.nextLine();

        System.out.println("Qual o ano de lançamento do filme: ");
        int anoLancamento = leitura.nextInt();

        System.out.println("Nota que você dá para o filme: ");
        double avaliacao = leitura.nextDouble();

        System.out.println("\n=====================");
        System.out.println("Nome do filme: " + filme);
        System.out.println("Ano de lançamento: " + anoLancamento);
        System.out.println("Nota do filme: " + avaliacao);


    }
}
