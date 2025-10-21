public interface Reproduzivel {
    public abstract void iniciarReproducao();
    public abstract void pausar(); 
    public abstract void avancar(double segundos); 
    public abstract boolean estaEmExecucao();
    public abstract String getFormatoAudio(); 
}
