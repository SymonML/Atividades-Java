public class Data {
    int ano;
    int mes;
    int dia;

    public Data(int ano, int mes, int dia){
        this.ano = ano;
        this.mes = mes;
        this.dia = dia;
    }
    public int getAno(){
        return ano;
    }
    public void setAno(int ano){
        this.ano = ano;
    }
    public int getMes(){
        return mes;
    }
    public void setMes(int mes){
        this.mes = mes;
    }
    public int getDia(){
        return dia;
    }
    public void set(int dia){
        this.dia = dia; 
    }
    public void displayData(){
        System.out.println(dia + "/" + mes + "/" + ano);
    }
    public void calcDias(){
        int totalDias = mes * 30;
        System.out.println("A qauntidade de dias é de: " + totalDias);
    }
    public void calcDias(boolean comMes){
        int totalDias = mes * 30;
        System.out.println("A qauntidade de dias é de: " + totalDias);
        switch(mes){
            case 1:
                System.out.println("Janeiro");
            break;
            case 2:
                System.out.println("Fevereiro");
            break;
            case 3:
                System.out.println("Março");
            break;
            case 4:
                System.out.println("Abril");
            break;
            case 5:
                System.out.println("maio");
            break;
            case 6:
                System.out.println("Junho");
            break;
            case 7:
                System.out.println("Julho");
            break;
            case 8:
                System.out.println("Agosto");
            break;
            case 9:
                System.out.println("Setembro");
            case 10:
                System.out.println("Outubro");
            break;
            case 11:
                System.out.println("Novembro");
            break;
            case 12:
                System.out.println("Dezembro");
            break;
            default:
                System.out.println("[ERROR] OPÇÃO INVÁLIDA");
            break;
            
        }
    }
}
