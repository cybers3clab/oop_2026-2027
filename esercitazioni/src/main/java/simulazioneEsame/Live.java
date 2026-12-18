package simulazioneEsame;

public class Live extends ContenutoAbstract{
    private final boolean includeChat;

    public Live(Codice codice, Titolo titolo, Anno annoPubblicazione, Categoria categoria, boolean includeChat) {
        super(codice, titolo, annoPubblicazione, categoria);
        this.includeChat = includeChat;
    }

    public boolean isIncludeChat() {
        return includeChat;
    }
}
