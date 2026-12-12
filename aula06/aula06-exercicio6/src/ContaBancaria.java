public class ContaBancaria {
    private double saldo;

    public ContaBancaria(double saldoInicial) {
        if(saldoInicial < 0) {
            throw new IllegalArgumentException("O saldo inicial não pode ser negativo");
        }
        saldo = saldoInicial;
    }

    public void sacar(double valor) throws SaldoInsuficienteException {
        if(valor <= 0) {
            throw new IllegalArgumentException("O valor do saque deve ser positivo");
        }

        if(valor > saldo) {
            throw new SaldoInsuficienteException("Saldo insuficiente para realizar o saque");
        }

        saldo -= valor;
    }

    public double obterSaldo() {
        return saldo;
    }
}
