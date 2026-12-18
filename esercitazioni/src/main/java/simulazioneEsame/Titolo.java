package simulazioneEsame;

public record Titolo(String titolo) {

    public Titolo {
        if (titolo == null || titolo.length() < 2 || titolo.length() > 50 || titolo.isBlank())
            throw new IllegalArgumentException("Titolo non valido");
    }
}
