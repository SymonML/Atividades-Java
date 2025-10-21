import java.util.ArrayList;
import java.util.List;


abstract class Curso {
    protected String titulo;
    protected String autor;
    protected int duracao; // em minutos
    protected String dificuldade;

    public Curso(String titulo, String autor, int duracao, String dificuldade) {
        this.titulo = titulo;
        this.autor = autor;
        this.duracao = duracao;
        this.dificuldade = dificuldade;
    }

    // Método abstrato
    public abstract int calcularDuracaoTotal();

    // Método concreto
    public void mostrarInformacoes() {
        System.out.println("=== Informações do Curso ===");
        System.out.println("Título: " + titulo);
        System.out.println("Autor: " + autor);
        System.out.println("Duração base: " + duracao + " minutos");
        System.out.println("Nível de dificuldade: " + dificuldade);
    }
}


interface Avaliacao {
    void avaliarConteudo(int nota);
    void mostrarAvaliacaoMedia();
}


class CursoVideo extends Curso implements Avaliacao {
    private List<Integer> avaliacoes;
    private List<Integer> duracaoVideos; // lista de vídeos individuais

    public CursoVideo(String titulo, String autor, int duracao, String dificuldade) {
        super(titulo, autor, duracao, dificuldade);
        avaliacoes = new ArrayList<>();
        duracaoVideos = new ArrayList<>();
    }

    public void adicionarVideo(int duracaoVideo) {
        duracaoVideos.add(duracaoVideo);
    }

    @Override
    public int calcularDuracaoTotal() {
        int total = 0;
        for (int d : duracaoVideos) {
            total += d;
        }
        return total;
    }

    @Override
    public void avaliarConteudo(int nota) {
        if (nota >= 1 && nota <= 5) {
            avaliacoes.add(nota);
        } else {
            System.out.println("A nota deve estar entre 1 e 5.");
        }
    }

    @Override
    public void mostrarAvaliacaoMedia() {
        if (avaliacoes.isEmpty()) {
            System.out.println("Nenhuma avaliação disponível.");
        } else {
            double media = avaliacoes.stream().mapToInt(Integer::intValue).average().orElse(0);
            System.out.printf("Média das avaliações: %.2f%n", media);
        }
    }

    @Override
    public void mostrarInformacoes() {
        super.mostrarInformacoes();
        System.out.println("Tipo: Curso em Vídeo");
        System.out.println("Quantidade de vídeos: " + duracaoVideos.size());
        System.out.println("Duração total: " + calcularDuracaoTotal() + " minutos");
    }
}


class CursoArtigo extends Curso implements Avaliacao {
    private List<Integer> avaliacoes;
    private int numeroDePaginas;
    private int tempoLeituraPorPagina; // em minutos

    public CursoArtigo(String titulo, String autor, int duracao, String dificuldade, int numeroDePaginas, int tempoLeituraPorPagina) {
        super(titulo, autor, duracao, dificuldade);
        this.numeroDePaginas = numeroDePaginas;
        this.tempoLeituraPorPagina = tempoLeituraPorPagina;
        avaliacoes = new ArrayList<>();
    }

    @Override
    public int calcularDuracaoTotal() {
        return numeroDePaginas * tempoLeituraPorPagina;
    }

    @Override
    public void avaliarConteudo(int nota) {
        if (nota >= 1 && nota <= 5) {
            avaliacoes.add(nota);
        } else {
            System.out.println("A nota deve estar entre 1 e 5.");
        }
    }

    @Override
    public void mostrarAvaliacaoMedia() {
        if (avaliacoes.isEmpty()) {
            System.out.println("Nenhuma avaliação disponível.");
        } else {
            double media = avaliacoes.stream().mapToInt(Integer::intValue).average().orElse(0);
            System.out.printf("Média das avaliações: %.2f%n", media);
        }
    }

    @Override
    public void mostrarInformacoes() {
        super.mostrarInformacoes();
        System.out.println("Tipo: Curso em Artigo");
        System.out.println("Número de páginas: " + numeroDePaginas);
        System.out.println("Tempo estimado de leitura total: " + calcularDuracaoTotal() + " minutos");
    }
}


