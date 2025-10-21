public class Pessoa {
    int idade;

    public Pessoa(int idade){
        this.idade = idade;
    }

    public int getIdade(){
        return idade;
    }

    public void verficIdade(){
        if(idade <= 17){
            System.out.println("O usuário é menor de idade");
        }
        else if(idade >= 18){
            System.out.println("Usuário maior de idade");
        }
        else{
            System.out.println("[ERROR] OPÇÃO INVÁLIDA, DIGITE NOVAMENTE!!!");
        }
    }
}
