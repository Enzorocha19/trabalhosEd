package pasta;

public class ContaPoupanca extends Conta {
    public int aniversarioConta;

    public ContaPoupanca(String numero, String titular, double saldo, String agencia, int aniversarioConta) {
        super(numero, titular, saldo, agencia);
        this.aniversarioConta = aniversarioConta;
    }

    @Override
    public double calcularSaldoFinal() {
        return getSaldo() * 1.02;
    }
}