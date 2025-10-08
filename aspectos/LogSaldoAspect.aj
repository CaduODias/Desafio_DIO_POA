package aspectos;

import banco.Conta;

public aspect LogSaldoAspect {

    pointcut verificarSaldo(Conta c, double valor):
        execution(void banco.Conta+.sacar(double)) && args(valor) && this(c);

    before(Conta c, double valor): verificarSaldo(c, valor) {
        if (c.getSaldo() < valor) {
            System.out.println("[ERRO] Saldo insuficiente para " + c.getTitular() +
                               ". Tentativa de saque: R$ " + valor +
                               " | Saldo disponível: R$ " + c.getSaldo());
            throw new RuntimeException("Saldo insuficiente!");
        }
    }

    after(Conta c, double valor): verificarSaldo(c, valor) {
        System.out.println("[LOG] Saque realizado com sucesso por " + c.getTitular());
    }
}
