public class Principal {
    public static void main(String[] args) {
        Conta contaCorrente = new ContaCorrente(1000.0);
        Conta contaPoupanca = new ContaPoupanca(2000.0);
        Conta contaDiversas = new Conta(500.0);

        Banco meuBanco = new Banco();
        meuBanco.adiciona(contaCorrente);
        meuBanco.adiciona(contaPoupanca);
        meuBanco.adiciona(contaDiversas);

        double taxaSelic = 0.05;

        System.out.printf("Saldo da Conta Corrente: R$ %.2f\n", contaCorrente.getSaldo());
        System.out.printf("Saldo da Conta Poupanca: R$ %.2f\n", contaPoupanca.getSaldo());
        System.out.printf("Saldo da Conta Generica: R$ %.2f\n", contaDiversas.getSaldo());
        System.out.println("Total de contas no banco: " + meuBanco.getTotalDeContas());

        AtualizadorDeContas atualizador = new AtualizadorDeContas();
        System.out.println("Atualizando todas as contas com taxa Selic de " + (taxaSelic * 100) + "%...\n");
        atualizador.atualizaTodas(meuBanco, taxaSelic);

        System.out.printf("Saldo da Conta Corrente: R$ %.2f\n", contaCorrente.getSaldo());
        System.out.printf("Saldo da Conta Poupanca: R$ %.2f\n", contaPoupanca.getSaldo());
        System.out.printf("Saldo da Conta Generica: R$ %.2f\n", contaDiversas.getSaldo());
    }
}
