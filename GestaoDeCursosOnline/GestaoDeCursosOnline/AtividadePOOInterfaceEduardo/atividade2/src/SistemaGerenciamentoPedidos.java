import java.util.ArrayList;
import java.util.List;

// ==========================
// Classe Abstrata: Pedido
// ==========================
abstract class Pedido {
    protected String idPedido;
    protected String dataPedido;
    protected double valorTotal;
    protected String cliente;

    public Pedido(String idPedido, String dataPedido, double valorTotal, String cliente) {
        this.idPedido = idPedido;
        this.dataPedido = dataPedido;
        this.valorTotal = valorTotal;
        this.cliente = cliente;
    }

    // Método abstrato
    public abstract double calcularValorFinal();

    // Método concreto
    public void exibirDetalhesPedido() {
        System.out.println("=== Detalhes do Pedido ===");
        System.out.println("ID do Pedido: " + idPedido);
        System.out.println("Data: " + dataPedido);
        System.out.println("Cliente: " + cliente);
        System.out.println("Valor Base: R$ " + String.format("%.2f", valorTotal));
    }
}

// ==========================
// Interface: Pagamento
// ==========================
interface Pagamento {
    void processarPagamento(double valor);
    void mostrarStatusPagamento();
}

// ==========================
// Subclasse: PedidoDelivery
// ==========================
class PedidoDelivery extends Pedido implements Pagamento {
    private double taxaEntrega;
    private boolean pagamentoRealizado;

    public PedidoDelivery(String idPedido, String dataPedido, double valorTotal, String cliente, double taxaEntrega) {
        super(idPedido, dataPedido, valorTotal, cliente);
        this.taxaEntrega = taxaEntrega;
        this.pagamentoRealizado = false;
    }

    @Override
    public double calcularValorFinal() {
        return valorTotal + taxaEntrega;
    }

    @Override
    public void processarPagamento(double valor) {
        double valorFinal = calcularValorFinal();
        if (valor >= valorFinal) {
            pagamentoRealizado = true;
            System.out.println("Pagamento realizado com sucesso! Troco: R$ " + String.format("%.2f", valor - valorFinal));
        } else {
            System.out.println("Pagamento insuficiente! Valor faltante: R$ " + String.format("%.2f", valorFinal - valor));
        }
    }

    @Override
    public void mostrarStatusPagamento() {
        System.out.println("Status do pagamento: " + (pagamentoRealizado ? "Pago ✅" : "Pendente ❌"));
    }

    @Override
    public void exibirDetalhesPedido() {
        super.exibirDetalhesPedido();
        System.out.println("Tipo: Delivery");
        System.out.println("Taxa de Entrega: R$ " + String.format("%.2f", taxaEntrega));
        System.out.println("Valor Final: R$ " + String.format("%.2f", calcularValorFinal()));
    }
}

// ==========================
// Subclasse: PedidoNoLocal
// ==========================
class PedidoNoLocal extends Pedido implements Pagamento {
    private int numeroMesa;
    private boolean pagamentoRealizado;

    public PedidoNoLocal(String idPedido, String dataPedido, double valorTotal, String cliente, int numeroMesa) {
        super(idPedido, dataPedido, valorTotal, cliente);
        this.numeroMesa = numeroMesa;
        this.pagamentoRealizado = false;
    }

    @Override
    public double calcularValorFinal() {
        return valorTotal; // Sem taxa adicional
    }

    @Override
    public void processarPagamento(double valor) {
        double valorFinal = calcularValorFinal();
        if (valor >= valorFinal) {
            pagamentoRealizado = true;
            System.out.println("Pagamento realizado com sucesso! Troco: R$ " + String.format("%.2f", valor - valorFinal));
        } else {
            System.out.println("Pagamento insuficiente! Valor faltante: R$ " + String.format("%.2f", valorFinal - valor));
        }
    }

    @Override
    public void mostrarStatusPagamento() {
        System.out.println("Status do pagamento: " + (pagamentoRealizado ? "Pago ✅" : "Pendente ❌"));
    }

    @Override
    public void exibirDetalhesPedido() {
        super.exibirDetalhesPedido();
        System.out.println("Tipo: No Local");
        System.out.println("Número da Mesa: " + numeroMesa);
        System.out.println("Valor Final: R$ " + String.format("%.2f", calcularValorFinal()));
    }
}
