public class ContaBancaria {

    private double saldo;
    private double limiteChequeEspecial;
    private double taxaPendente;

    public ContaBancaria(double depositoInicial) {
    this.saldo = depositoInicial;
    //this.taxaPendente = 0;

    if (depositoInicial <= 1000.0) {
        this.limiteChequeEspecial = 50.0;
    } else {
        this.limiteChequeEspecial = depositoInicial * 0.5;
    }

    }

    public double consultarSaldo() {
     
        return saldo;
    }
    public double consultarChequeEspecial() {

    return limiteChequeEspecial;
    }
    public boolean estaUsandoChequeEspecial() {

        return saldo < 0;
    }
    public void depositar(double valor) {

        saldo = saldo + valor;
        if (saldo >= taxaPendente) {
            saldo = saldo - taxaPendente;
            taxaPendente = 0;
        }
    }
    public void sacar(double valor){
        if (valor <= saldo + limiteChequeEspecial) {
            saldo = saldo - valor;
        if (saldo < 0){
            double usado = Math.min(valor, -saldo);
            taxaPendente = taxaPendente + usado * 0.2;
        }    
        } else {
            System.out.println("Saldo insuficiente para realizar o saque.");
        }
    }
    public void pagarBoleto(double valorBoleto){
        if (valorBoleto <= saldo + limiteChequeEspecial) {
            saldo = saldo - valorBoleto;
        } else {
            System.out.println("Saldo insuficiente para pagar o boleto.");
        }

        

    }

}
    

