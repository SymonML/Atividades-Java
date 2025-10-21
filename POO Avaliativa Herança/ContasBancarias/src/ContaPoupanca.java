public class ContaPoupanca extends Conta {
    public ContaPoupanca(double saldoInicial) {
        super(saldoInicial);
    }
    @Override
    public void atualiza(double taxaSelic) {
        this.saldo = this.saldo * (1 + 0.75 * taxaSelic);
    }
}
