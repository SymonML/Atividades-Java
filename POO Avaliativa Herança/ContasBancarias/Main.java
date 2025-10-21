class Produto {
    private String nome;
    private double preço;

    public Produto(String nome, double preço){
        this.nome = nome;
        this.preço = preço;
    }

    public String getNome(){
        return nome;
    }

    public double getPreço(){
        return preço;
    }

    public void exibirInfo(){
        System.out.println("O produto " + nome + "sai no valor de " + preço + " reais");
    }
}

public class Main{
    public static void main (String[] args){
        Produto produto1 = new Produto ("Garrafa ", 19.90 );
        Produto produto2 = new Produto ("Camiseta ", 15.99);
        produto1.exibirInfo();
        produto2.exibirInfo();
    }
}