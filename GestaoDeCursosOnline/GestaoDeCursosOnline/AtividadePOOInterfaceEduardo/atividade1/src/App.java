public class App {
    public class SistemaGestaoCursos {
    public static void main(String[] args) {
        // Curso em vídeo
        CursoVideo cursoVideo = new CursoVideo("Java para Iniciantes", "Simon Moreira", 0, "Fácil");
        cursoVideo.adicionarVideo(15);
        cursoVideo.adicionarVideo(20);
        cursoVideo.adicionarVideo(25);

        cursoVideo.avaliarConteudo(5);
        cursoVideo.avaliarConteudo(4);
        cursoVideo.avaliarConteudo(3);

        cursoVideo.mostrarInformacoes();
        cursoVideo.mostrarAvaliacaoMedia();

        System.out.println("\n------------------------------\n");

        // Curso em artigo
        CursoArtigo cursoArtigo = new CursoArtigo("Introdução à Criptografia", "Simon Moreira", 0, "Intermediário", 10, 5);
        cursoArtigo.avaliarConteudo(4);
        cursoArtigo.avaliarConteudo(5);

        cursoArtigo.mostrarInformacoes();
        cursoArtigo.mostrarAvaliacaoMedia();
    }
}

}
