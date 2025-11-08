package exercicio_final;

import java.util.Scanner;

public class Banco {
    public static void main(String[] args) {
        Scanner leitura = new Scanner(System.in);

        String tipoConta = "Corrente";
        double saldo = 2500.00;

        System.out.print("Informe o nome de usuário: ");
        String nome = leitura.next();

        System.out.println("===========================");
        System.out.println("Bem vindo novamente "  + nome);
        System.out.println("Tipo de conta: " + tipoConta);
        System.out.printf("Saldo Atual: %.2f\n", saldo);
        System.out.println("===========================");

        String menu = """
                ** INFORME SUA OPÇÃO **
                    
                1 - Consultar Saldo
                2 - Transferir Valor
                3 - Receber Valor
                4 - Sacar
                5 - Sair
                
                Informe a escolha:
                """;

        int opcao = 0;

        while (opcao != 5){
            System.out.print(menu);
            opcao = leitura.nextInt();

            System.out.println("===========================");


            switch (opcao){
                case 1:
                    System.out.printf("Saldo Atual: %.2f\n", saldo);
                    System.out.println("===========================");
                    break;
                case  2:
                    System.out.print("Informe o valor a transferir: ");
                    double valTransferencia = leitura.nextDouble();

                    if(valTransferencia > 0){
                        saldo -= valTransferencia;
                        System.out.printf("Saldo Atualizado: %.2f\n", saldo);
                        System.out.println("===========================");
                    } else {
                        System.out.printf("Opção inválida, informe uma nova opção: ");
                    }
                    break;
                case 3:
                    System.out.print("Informe o valor a receber: ");
                    double valReceber = leitura.nextDouble();

                    if(valReceber > 0){
                        saldo += valReceber;
                        System.out.printf("Saldo Atualizado: %.2f\n", saldo);
                        System.out.println("===========================");
                    } else {
                        System.out.printf("Opção inválida, informe uma nova opção: ");
                    }
                    break;
                case 4:
                    System.out.print("Informe o valor do saque: ");
                    double valSaque = leitura.nextDouble();

                    if(valSaque > 0){
                        saldo -= valSaque;
                        System.out.printf("Saldo Atualizado: %.2f\n", saldo);
                        System.out.println("===========================");
                    } else {
                        System.out.printf("Opção inválida, informe uma nova opção: ");
                    }
                    break;
                case 5:
                    break;
                default:
                    System.out.printf("Informe uma opção: ");
            }
        }
    }
}
