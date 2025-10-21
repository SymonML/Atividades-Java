import java.util.Date;
import java.util.Objects;

public abstract class ConteudoMidia {
    private int idConteudo;
    private String titulo;
    private String autorDiretor;
    private String caminhoArquivo;
    private String genero;
    private Date dataLancamento;

    public ConteudoMidia(int idConteudo, String titulo, String autorDiretor, String caminhoArquivo, Date dataLancamento, String genero,) {
        this.idConteudo = idConteudo;
        this.titulo = titulo;
        this.autorDiretor = autorDiretor;
        this.caminhoArquivo = caminhoArquivo;
        this.dataLancamento = dataLancamento;
        this.genero = genero;
    }

    public abstract int calcularDuracaoMinutos();

    public String getTitulo() {
        return titulo;
    }

    public void catalogar() {
        System.out.println("Mídia: " + titulo + ", autor/diretor: " + autorDiretor + ", gênero: " + genero + ", lançamento em: " + dataLancamento);
    }

    protected String gerarHash() {
       return Objects.hash(titulo, autorDiretor, idConteudo);
    }

    public String getCaminhoArquivo() {
        return this.caminhoArquivo;
    }

    public void setCaminhoArquivo(String caminho) {
        this.caminhoArquivo = caminho;
    }
}
