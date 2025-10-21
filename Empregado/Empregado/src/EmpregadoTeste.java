public class EmpregadoTeste {
    public static void main(String[]args){
        Empregado empregado1 = new Empregado("Maria", "Fernanda", 1600.00);
        Empregado empregado2 = new Empregado("João", "Luis", 2400.00);
        Empregado empregado3 = new Empregado("Fábio", "Luis", 3600.00);
        empregado1.aumento10();
        empregado2.aumento10();
        empregado3.aumento10();
    }
}
