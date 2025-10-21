public class Conta {
     protected double saldo;

    public Conta(double saldoInicial) {
        this.saldo = saldoInicial;
    }

    public void deposita(double valor) {
        this.saldo += valor;
    }

    public boolean retira(double valor) {
        if (this.saldo >= valor) {
            this.saldo -= valor;
            return true;
        }
        return false;
    }

    public void atualiza(double taxaSelic) {
        this.saldo = this.saldo * (1 + taxaSelic);
    }

    public double getSaldo() {
        return this.saldo;
    }

}
