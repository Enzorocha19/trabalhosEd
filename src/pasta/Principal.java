package pasta;

public class Principal {
    public static void main(String[] args) { 
        ContaCorrente cc = new ContaCorrente("123", "João", 1000.0, "001", 500.0);
        Conta conta2 = new ContaPoupanca("456", "Maria", 2000.0, "002", 15);
        Conta conta3 = new ContaSalario("789", "Carlos", 1500.0, "003", "Empresa X");

        cc.depositar(500.0);
        cc.sacar(300.0);     

        conta2.depositar(1000.0);
        conta2.sacar(500.0);

        conta3.depositar(200.0);
        conta3.sacar(1200.0);
        conta3.sacar(800.0);
       
        Conta[] contas = {cc, conta2, conta3}; 

        for (Conta conta : contas) {
            System.out.println("Titular: " + conta.getTitular());
            System.out.println("Saldo Final: R$ " + conta.calcularSaldoFinal());
            System.out.println("----------");
        }
    }
}