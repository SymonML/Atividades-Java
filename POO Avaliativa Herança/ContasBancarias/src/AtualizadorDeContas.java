public class AtualizadorDeContas {
     public void atualizaTodas(Banco banco, double taxaSelic) {
        for (Conta c : banco.getContas()) {
            c.atualiza(taxaSelic);
        }
    }
}
