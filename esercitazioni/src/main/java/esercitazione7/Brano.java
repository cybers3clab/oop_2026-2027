package esercitazione7;

import java.util.List;

public class Brano extends ContenutoAudio{
    private String testo;

    public Brano(int id, String nome, List<String> autori, String genere, int durata, String testo) {
        super(id,nome,autori,genere,durata);

        if (testo == null || testo.isBlank())
            throw new IllegalArgumentException("Brano non valido");
        this.testo = testo;
    }

    public String getTesto() {
        return this.testo;
    }
}
