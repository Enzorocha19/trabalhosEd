package pasta;

public class ContaSalario extends Conta {
    public String empresaConveniada;

    public ContaSalario(String numero, String titular, double saldo, String agencia, String empresaConveniada) {
        super(numero, titular, saldo, agencia);
        this.empresaConveniada = empresaConveniada;
    }

    @Override
    public void sacar(double valor) {
        if (valor > 0 && valor <= 1000.0 && valor <= getSaldo()) {
            super.sacar(valor);
        }
    }

    @Override
    public double calcularSaldoFinal() {
        return getSaldo(); // Sem alteração
    }
}