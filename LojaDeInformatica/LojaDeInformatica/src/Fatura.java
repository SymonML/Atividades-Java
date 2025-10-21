public class Fatura {
    String numero;
    String descricao;
    int quantItem;
    double preco;

    public Fatura(String numero, String descricao, int quantItem, double preco){
        this.numero = numero;
        this.descricao = descricao;
        this.quantItem = quantItem;
        this.preco = preco;
    }
    public String getNumero(){
        return numero;
    }
    public void setNumero(String numero){
        this.numero = numero;
    }
    public String getDescricao(){
        return descricao;
    }
    public void setDescricao(String descricao){
        this.descricao = descricao;
    }
    public int getQuantItem(){
        return quantItem;
    }
    public void setQuantItem(int quantItem){
        this.quantItem = quantItem;
    }
    public double getPreco(){
        return preco;
    }
    public void setPreco(double preco){
        this.preco = preco;
    }
    public void getTotalFatura(){
        double totalFatura = quantItem * preco;
        if(totalFatura < 0){
            totalFatura = 0.0;
            System.out.println("Valor total da fatura é:" + totalFatura);
        }
        else{
            System.out.println("Valor total da fatura é:" + totalFatura);
        }
    }
}
