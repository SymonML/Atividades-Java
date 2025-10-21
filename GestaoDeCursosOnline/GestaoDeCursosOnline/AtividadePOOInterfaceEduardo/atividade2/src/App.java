public class App {
    
public class SistemaGerenciamentoPedidos {
    public static void main(String[] args) {
        // Criando pedidos de exemplo
        PedidoDelivery pedido1 = new PedidoDelivery("D001", "16/10/2025", 80.00, "Simon Moreira", 10.00);
        PedidoNoLocal pedido2 = new PedidoNoLocal("L001", "16/10/2025", 120.00, "Maria Santos", 5);

        // Exibindo detalhes e processando pagamentos
        System.out.println("------ PEDIDO DELIVERY ------");
        pedido1.exibirDetalhesPedido();
        pedido1.processarPagamento(100.00);
        pedido1.mostrarStatusPagamento();

        System.out.println("\n------ PEDIDO NO LOCAL ------");
        pedido2.exibirDetalhesPedido();
        pedido2.processarPagamento(110.00);
        pedido2.mostrarStatusPagamento();
    }
}

}
