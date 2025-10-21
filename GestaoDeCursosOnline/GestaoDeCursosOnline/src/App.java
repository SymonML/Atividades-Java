abstract class Curso {
    String titulo;
    String autor;
    int duracao;
    String dificuldade;

    abstract Curso(String titulo, String autor, int duracao, String dificuldade){
        this.titulo = titulo;
        this.autor = autor;
        this.duracao = duracao;
        this.dificuldade = dificuldade;

    }
    public void calcularDuracaoTotal(){
        int totalDuracao += duracao;
        System.out.println("A duração total do curso é:" + totalDuracao);
    }
    public void mostrarInformções(){
        
    }

}
