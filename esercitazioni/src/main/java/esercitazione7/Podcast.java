package esercitazione7;

import java.util.List;

public class Podcast extends ContenutoAudio{
    private int numeroEpisodi;

    public Podcast(int id, String titolo, List<String> autori, String genere, int durata, int numeroEpisodi) {
        super(id, titolo, autori, genere, durata);

        if (numeroEpisodi < 0)
            throw new IllegalArgumentException("Podcast non valido");
        this.numeroEpisodi = numeroEpisodi;
    }

    public int getNumeroEpisodi() {
        return numeroEpisodi;
    }
}

