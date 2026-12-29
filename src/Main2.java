import java.util.Scanner;

   public class Main2 { 

    public static void main(String[] args) throws Exception {
        Scanner teclado = new Scanner(System.in);

        System.out.print("Digite o valor do depósito inicial: ");
        ContaBancaria conta = new ContaBancaria(teclado.nextDouble());

        int opcao;

        do {
            System.out.println("\nEscolha uma opção:");
            System.out.println("1 - Consultar saldo");
            System.out.println("2 - Consultar limite do cheque especial");
            System.out.println("3 - Sacar");
            System.out.println("4 - Depositar");
            System.out.println("5 - Pagar boleto");
            System.out.println("6 - Sair");
            System.out.print("Opção: ");
            opcao = teclado.nextInt();

            switch (opcao) {
                case 1:
                    System.out.println("Saldo atual: " + conta.consultarSaldo());
                    break;
                case 2:
                    System.out.println("Limite do cheque especial: " + conta.consultarChequeEspecial());
                    break;
                case 3:
                    System.out.print("Digite o valor a ser sacado: ");
                    double valorSaque = teclado.nextDouble();
                    conta.sacar(valorSaque);
                    break;
                case 4:
                    System.out.print("Digite o valor a ser depositado: ");
                    double valorDeposito = teclado.nextDouble();
                    conta.depositar(valorDeposito);
                    break;
                case 5:
                    System.out.print("Digite o valor do boleto a ser pago: ");
                    double valorBoleto = teclado.nextDouble();
                    conta.pagarBoleto(valorBoleto);
                    break;
                case 6:
                    System.out.println("Saindo...");
                    break;
                default:
                    System.out.println("Opção inválida. Tente novamente.");
            }
        } while (opcao != 6);
        
    }

    
}
