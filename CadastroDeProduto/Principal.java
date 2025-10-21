public class Principal {
    public static void main(String[]args){
        Produto produto1 = new Produto("Café", 35.50);
        Produto produto2 = new Produto("leite", 12.99);

        produto1.exibirInfo();
        produto2.exibirInfo();
    }
}
