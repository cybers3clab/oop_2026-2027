package esercitazione9;

public record RichiestaHTTP(String ipSorgente, Metodo metodo, int returnCode, String risorsa) {

    public static enum Metodo {
        GET, POST, PUT, DELETE
    }

    public RichiestaHTTP {
        if (ipSorgente == null || ipSorgente.isBlank() || metodo == null || returnCode < 100 || returnCode > 599 || risorsa == null || risorsa.isBlank()) {
            throw new IllegalArgumentException("Richiesta HTTP non valida");
        }
    }
}
