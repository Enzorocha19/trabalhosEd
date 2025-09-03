package pasta;

public abstract class Conta {
    private String numero;
    private String titular;
    private double saldo;
    private String agencia;

    public Conta(String numero, String titular, double saldo, String agencia) {
        this.numero = numero;
        this.titular = titular;
        this.saldo = saldo;
        this.agencia = agencia;
    }

    public void depositar(double valor) {
        if (valor > 0) {
            this.saldo += valor;
        }
    }

    public void sacar(double valor) {
        if (valor > 0 && valor <= this.saldo) {
            this.saldo -= valor;
        }
    }

    public double getSaldo() {
        return saldo;
    }

    public String getTitular() {
        return titular;
    }

    public String getNumero() {
        return numero;
    }

    public String getAgencia() {
        return agencia;
    }

    protected void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public abstract double calcularSaldoFinal();
}