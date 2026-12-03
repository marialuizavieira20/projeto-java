package school.sptech;
public abstract class Livro {
    private int id;
    private String titulo;
    private String autor;
    private int anoPublicacao;

    protected Livro(String titulo, String autor, int anoPublicacao) {
        this.titulo = titulo;
        this.autor = autor;
        this.anoPublicacao = anoPublicacao;
    }

    public abstract String getTipo();
    public abstract String getDetalhe();

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getTitulo() { return titulo; }
    public String getAutor() { return autor; }
    public int getAnoPublicacao() { return anoPublicacao; }

    @Override
    public String toString() {
        return String.format("[%d] %-9s | %s - %s (%d) | %s",
                id, getTipo(), titulo, autor, anoPublicacao, getDetalhe());
    }
}