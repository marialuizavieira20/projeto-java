package school.sptech;

public class Fantasia extends Livro {
    private String universo;

    public Fantasia(String titulo, String autor, int ano, String universo) {
        super(titulo, autor, ano);
        this.universo = universo;
    }

    public String getUniverso() { return universo; }

    @Override public String getTipo() { return "FANTASIA"; }
    @Override public String getDetalhe() { return "Universo: " + universo; }
}