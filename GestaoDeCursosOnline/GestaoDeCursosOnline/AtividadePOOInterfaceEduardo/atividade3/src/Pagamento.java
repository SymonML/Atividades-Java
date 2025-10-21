
interface Pagamento {
    void processarPagamento();
}

class Funcionario implements Pagamento {
    protected String nome;
    protected double salario;

    public Funcionario(String nome, double salario) {
        this.nome = nome;
        this.salario = salario;
    }

    @Override
    public void processarPagamento() {
        System.out.println("Pagamento processado para o funcionário " + nome + 
                           " no valor de R$ " + String.format("%.2f", salario));
    }

    public double getSalario() {
        return salario;
    }

    public String getNome() {
        return nome;
    }
}


class Gerente extends Funcionario {
    public Gerente(String nome, double salario) {
        super(nome, salario);
    }

    @Override
    public void processarPagamento() {
        double salarioComBonus = salario * 1.20; // 20% de bônus
        System.out.println("Pagamento processado para o GERENTE " + nome +
                           " com bônus de 20%: R$ " + String.format("%.2f", salarioComBonus));
    }
}


class Vendedor extends Funcionario {
    public Vendedor(String nome, double salario) {
        super(nome, salario);
    }

    @Override
    public void processarPagamento() {
        double salarioComBonus = salario * 1.10; // 10% de bônus
        System.out.println("Pagamento processado para o VENDEDOR " + nome +
                           " com bônus de 10%: R$ " + String.format("%.2f", salarioComBonus));
    }
}

