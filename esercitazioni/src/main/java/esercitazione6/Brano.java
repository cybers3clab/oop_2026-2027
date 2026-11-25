package esercitazione6;

public record Brano(String titolo, String autore, String genere, int durata) {
    public Brano{
        if (titolo == null || autore == null || genere == null || durata <= 0 || titolo.isEmpty() || autore.isEmpty() || genere.isEmpty()) {
            throw new IllegalArgumentException("Brano non valido!");
        }
    }
}
