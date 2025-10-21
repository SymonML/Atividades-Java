public class Hotel {
    String hospede;
    int quartos;
    int noites;

    public Hotel(String hospede, int quartos, int noites){
        this.hospede = hospede;
        this.quartos = quartos;
        this.noites = noites;
    }
    public Hotel(String hospede, int quartos){
        this.hospede = hospede;
        this.quartos = quartos;
        this.noites = 1;
    }
    public void valorReserv(){
        double diaria = 150.00;
        double vlrTotal = diaria * quartos * noites;
        System.out.println("O valor total é: " + vlrTotal);
    }
    public void valorReserv(boolean comDesconto){
        double diaria = 150.00;
        double vlrTotal = diaria * noites * noites;
        if(comDesconto){
            double vlrDesconto = vlrTotal - (vlrTotal * 0.10);
            System.out.println("O valor a ser pago com desconto será de: " + vlrDesconto);
        }
        else{
            System.out.println("O valor total é: " + vlrTotal);
        }
    }
}
