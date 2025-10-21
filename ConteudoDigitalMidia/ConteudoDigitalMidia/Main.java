import java.util.Date;

public class Main {
    public static void main(String[] args) {
        Filme filme1 = new Filme(1, "As tranças do rei careca", "Symon Moreira", "C:/midias/origem.mp4", new Date(), "Romance", 148);

        filme1.catalogar("08/11/2022");
        System.out.println("Hash gerado: " + filme1.gerarHash());
        System.out.println("Duração: " + filme1.calcularDuracaoMinutos() + " minutos");

        filme1.exibir();
        filme1.iniciarReproducao();
        filme1.avancar(60);
        filme1.pausar();
    }
}

