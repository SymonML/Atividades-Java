public class FaturaTeste {
    public static void main(String[]args){
        Fatura produto1 = new Fatura("11111", "Mouse", 1, 35.90);
        Fatura produto2 = new Fatura("2222", "Teclado", 1, 89.90);
        produto1.getTotalFatura();
        produto2.getTotalFatura();
    }
}