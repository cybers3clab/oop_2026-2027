package esercitazione9;

public abstract class CategoriaAttacco {
    private final String nome;

    public CategoriaAttacco(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

    public abstract boolean verifica(String payload);
}
