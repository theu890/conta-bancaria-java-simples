public class Main {

    public static void main(String[] args) throws Exception {

        ContaBancaria conta = new ContaBancaria(1000.0);
        System.out.println(conta.consultarSaldo());
        System.out.println(conta.consultarChequeEspecial());
        System.out.println(conta.estaUsandoChequeEspecial());
        conta.depositar(500.0);
        System.out.println(conta.consultarSaldo());
        conta.sacar(1300.0);
        System.out.println(conta.consultarSaldo());
        System.out.println(conta.estaUsandoChequeEspecial());
        conta.pagarBoleto(100.0);
        System.out.println(conta.consultarSaldo());
        conta.depositar(260.0);
        System.out.println(conta.consultarSaldo());
    }
}

    
       












  