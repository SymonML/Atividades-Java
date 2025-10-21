public class Empregado {
    String nome;
    String sobrenome;
    double salarioMensal;

    public Empregado(String nome, String sobrenome, double salarioMensal){
        this.nome = nome;
        this.sobrenome = sobrenome;
        this.salarioMensal = salarioMensal;
    }
    public String getNome(){
        return nome;
    }
    public void setNome(String nome){
        this.nome = nome;
    }
    public String getSobrenome(String sobrenome){
        return sobrenome;
    }
    public void setSobrenome(String sobrenome){
        this.sobrenome = sobrenome;
    }
    public double getSalarioMensal(){
        return salarioMensal;
    }
    public void setSalarioMensal(double salarioMensal){
        this.salarioMensal = salarioMensal;
    }
    public void aumento10(){
        double aumento = salarioMensal * 0.10;
        double salarioAumento = salarioMensal + aumento;
        System.out.println("O valor do salário com aumento é de: " + salarioAumento);
    }

}
