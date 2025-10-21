public class Principal {
    public static void main(String[]args){
        Hotel hospede1 = new Hotel("Maria Fernada", 2, 5);
        System.out.println("Valores de Maria Fernanda");
        hospede1.valorReserv(true);
        
        Hotel hospede2 = new Hotel("Alicia", 2);
        System.out.println("\nValores de Alicia");
        hospede2.valorReserv();
    }
}
