package simulazioneEsame;

public abstract class ContenutoAbstract implements Contenuto {
    protected final Codice codice;
    protected final Titolo titolo;
    protected final Anno annoPubblicazione;
    protected final Categoria categoria;

    public ContenutoAbstract(Codice codice, Titolo titolo, Anno annoPubblicazione, Categoria categoria) {
        if (codice == null || titolo == null || annoPubblicazione == null || categoria == null) {
            throw new IllegalArgumentException("Contenuto non valido");
        }
        this.codice = codice;
        this.titolo = titolo;
        this.annoPubblicazione = annoPubblicazione;
        this.categoria = categoria;
    }

    @Override
    public Codice codice() {
        return codice;
    }

    @Override
    public Titolo titolo() {return titolo; }

    @Override
    public Anno annoPubblicazione() {
        return annoPubblicazione;
    }

    @Override
    public Categoria categoria() {
        return categoria;
    }

    @Override
    public final boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || this.getClass() != o.getClass()) return false;
        ContenutoAbstract contenuto = (ContenutoAbstract) o;
        return this.codice().equals(contenuto.codice());
    }

    @Override
    public final int hashCode() {
        return this.codice().hashCode();
    }

    @Override
    public String toString() {
        return String.format("Contenuto [%s]: %s", this.codice(), this.titolo());
    }
}
