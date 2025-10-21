import java.util.ArrayList;

public class Banco {
    private ArrayList<Conta> contas = new ArrayList<>();

    public void adiciona(Conta c) {
        contas.add(c);
    }

    public int getTotalDeContas() {
        return contas.size();
    }

    public ArrayList<Conta> getContas() {
        return this.contas;
    }
}
