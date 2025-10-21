public class App {
    public class TestePagamento {
    public static void main(String[] args) {
        // Criando instâncias
        Funcionario funcionario = new Funcionario("Carlos", 3000.00);
        Gerente gerente = new Gerente("Ana", 5000.00);
        Vendedor vendedor = new Vendedor("João", 2500.00);

        // Demonstração de Polimorfismo
        Pagamento[] pagamentos = { funcionario, gerente, vendedor };

        System.out.println("=== PROCESSANDO PAGAMENTOS ===");
        for (Pagamento p : pagamentos) {
            p.processarPagamento();
        }
    }
}
}
