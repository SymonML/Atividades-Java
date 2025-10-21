public class Principal {
    public static void main(String[] args){
        Carro carro1 = new Carro();
        carro1.marca = "Toyota";
        carro1.modelo = "Supra";
        carro1.ano = 1998;
        
        Carro carro2 = new Carro();
        carro2.marca = "Nissan";
        carro2.modelo = "GTR Skyline";
        carro2.ano = 1999;

        Carro carro3 = new Carro();
        carro3.marca = "Mitsubishi";
        carro3.modelo = "Lancer Evolution";
        carro3.ano = 2002;

        carro1.exibirDetalhes();
        carro2.exibirDetalhes();
        carro3.exibirDetalhes();
    }
}