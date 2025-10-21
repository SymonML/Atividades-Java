public class ContaCorrente extends Conta {
    public ContaCorrente(double saldoInicial) {
        super(saldoInicial);
    }
    @Override
    public void atualiza(double taxaSelic) {
        this.saldo = this.saldo * (1 + 2 * taxaSelic) - 15.0;
    }
}
