import java.util.Date;

public class Filme extends ConteudoMidia implements Reproduzivel, Exibivel{
    private int duracao;
    private boolean emExecucao;

    public Filme(int idConteudo, String titulo, String autorDiretor, String caminhoArquivo, Date dataLancamento, String genero, int duracao) {super(idConteudo, titulo, autorDiretor, caminhoArquivo, dataLancamento, genero)
        this.duracao = duracao;
        this.emExecucao = false;
}

    @Override
    public int calcularDuracaoMinutos() {
        return duracao;
    }

    @Override
    public void iniciarReproducao() {
        emExecucao = true;
        System.out.println("Reproduzindo filme: " + getTitulo());
    }

    @Override
    public void pausar() {
        emExecucao = false;
        System.out.println("⏸ Filme pausado: " + getTitulo());
    }

    @Override
    public void avancar(double segundos) {
        System.out.println("Avançando " + segundos + " segundos no filme " + getTitulo());
    }

    @Override
    public boolean estaEmExecucao() {
        return emExecucao;
    }

    @Override
    public String getFormatoAudio() {
        return "Dolby Digital 5.1";
    }

    @Override
    public void exibir() {
        System.out.println("Exibindo o filme '" + getTitulo() + "' na tela.");
    }

    @Override
    public void redimensionar(int largura, int altura) {
        System.out.println("🔧 Redimensionando vídeo para " + largura + "x" + altura);
    }
}
