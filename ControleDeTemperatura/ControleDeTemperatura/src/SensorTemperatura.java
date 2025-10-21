public class SensorTemperatura {
    int temperatura;

    public SensorTemperatura(int temperatura){
        this.temperatura = temperatura;
    }

    public int getTemp(){
        if(temperatura >= 20 && temperatura < 25){
            System.out.println("Temperatura ideal para o ambiente");
        }
        else{
            System.out.println("Altere a temperatura pera mais adequada!");
        }
        return temperatura;
    }
    public void mostrarTemp(){
        System.out.println("A temperatura adicionada é: " + temperatura);
    }
}
