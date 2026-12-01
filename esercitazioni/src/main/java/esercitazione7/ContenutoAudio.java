package esercitazione7;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public abstract class ContenutoAudio {

    protected final int id;
    protected final String titolo;
    protected final List<String> artisti;
    protected final String genere;
    protected final int durata;

    public ContenutoAudio(int id, String titolo, List<String> artisti, String genere, int durata) {
        this.id = id;
        if (titolo == null || titolo.isBlank() || artisti == null || artisti.isEmpty() || genere == null || genere.isBlank() || durata < 0) {
            throw new IllegalArgumentException("Contenuto audio non valido");
        }
        this.titolo = titolo;
        this.artisti = new ArrayList<>(artisti);
        this.genere = genere;
        this.durata = durata;
    }

    public int getId() {
        return this.id;
    }

    public String getTitolo() {
        return this.titolo;
    }

    public List<String> getArtisti() {
        return Collections.unmodifiableList(artisti);
    }

    public String getGenere() {
        return this.genere;
    }

    public int getDurata() {
        return this.durata;
    }

    @Override
    public String toString() {
        return "[ContenutoAudio]: titolo= " + titolo;
    }

    @Override
    public final boolean equals(Object o) {
        if (o == this)
            return true;
        if (o == null || getClass() != o.getClass())
            return false;
        ContenutoAudio that = (ContenutoAudio) o;
        return this.id == that.id;
    }

    @Override
    public final int hashCode() {
        return this.id;
    }
}
