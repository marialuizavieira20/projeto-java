package school.sptech;

public class Suspense extends Livro {
    private int nivelTensao;

    public Suspense(String titulo, String autor, int ano, int nivelTensao) {
        super(titulo, autor, ano);
        if (nivelTensao < 1 || nivelTensao > 5)
            throw new IllegalArgumentException("Nível de tensão deve ser de 1 a 5.");
        this.nivelTensao = nivelTensao;
    }

    public int getNivelTensao() { return nivelTensao; }

    @Override public String getTipo() { return "SUSPENSE"; }
    @Override public String getDetalhe() { return "Nível de tensão: " + nivelTensao + "/5"; }
}