package banco;

public class BancoMain {
    public static void main(String[] args) {
        Conta c1 = new ContaCorrente("Carlos", 500);
        Conta c2 = new ContaPoupanca("Eduarda", 200);

        c1.depositar(100);
        c1.sacar(400);
        c2.sacar(300); // Aqui o aspecto detectará saldo insuficiente
    }
}
