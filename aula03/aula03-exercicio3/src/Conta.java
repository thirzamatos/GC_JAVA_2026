public abstract class Conta {
    protected double saldo;

    public Conta(double saldoInicial) {
        if(saldoInicial < 0)
            throw new IllegalArgumentException("Saldo inválido");

        saldo = saldoInicial;
    }

    public void sacar(double valor) {
        if(valor <= 0 || valor > saldo)
            throw new IllegalArgumentException("Saque inválido ou saldo insuficiente");

        saldo -= valor;
    }

    public void depositar(double valor) {
        if(valor <= 0)
            throw new IllegalArgumentException("Depósito inválido");

        saldo += valor;
    }

    public double obterSaldo() {
        return saldo;
    }
}
