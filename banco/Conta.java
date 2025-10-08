package banco;

public abstract class Conta {
    protected String titular;
    protected double saldo;

    public Conta(String titular, double saldoInicial) {
        this.titular = titular;
        this.saldo = saldoInicial;
    }

    public String getTitular() {
        return titular;
    }

    public double getSaldo() {
        return saldo;
    }

    public void depositar(double valor) {
        saldo += valor;
        System.out.println("Depósito de R$ " + valor + " realizado com sucesso. Saldo atual: R$ " + saldo);
    }

    public void sacar(double valor) {
        saldo -= valor;
        System.out.println("Saque de R$ " + valor + " realizado. Saldo restante: R$ " + saldo);
    }
}
