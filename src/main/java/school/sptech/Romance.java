package school.sptech;

public class Romance extends Livro {
    private String subgenero;

    public Romance(String titulo, String autor, int ano, String subgenero) {
        super(titulo, autor, ano);
        this.subgenero = subgenero;
    }

    public String getSubgenero() { return subgenero; }

    @Override public String getTipo() { return "ROMANCE"; }
    @Override public String getDetalhe() { return "Subgênero: " + subgenero; }
}
