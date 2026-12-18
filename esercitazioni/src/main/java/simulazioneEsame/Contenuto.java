package simulazioneEsame;

public interface Contenuto extends Comparable<Contenuto> {
    enum Categoria {
        COMEDY, FOOD, STUDY
    }

    Codice codice();
    Titolo titolo();
    Anno annoPubblicazione();
    Categoria categoria();

    default int compareTo(Contenuto contenuto){
        int confrontoAnno = Integer.compare(this.annoPubblicazione().annoPubblicazione(), contenuto.annoPubblicazione().annoPubblicazione());
        if (confrontoAnno == 0)
            return this.codice().codice().compareTo(contenuto.codice().codice());
        return confrontoAnno;
    }
}
