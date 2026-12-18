package simulazioneEsame;

import java.util.*;

public class FeedImpl<T extends Contenuto> extends FeedAbstract<T> {
    private final List<T> contenuti;

    public FeedImpl() {
        this.contenuti = new LinkedList<>();
    }

    @Override
    public void aggiungi(T contenuto) {
        this.contenuti.add(contenuto);
    }

    @Override
    public int size() {
        return this.contenuti.size();
    }

    @Override
    public T rimuovi() {
        return this.contenuti.removeFirst();
    }

    @Override
    public Iterator<T> iterator() {
        return Collections.unmodifiableList(contenuti).iterator();
    }

    public void importa(Collection<? extends T> sorgente) {    // produttore: extends
        for (T c : sorgente)
            aggiungi(c);
    }

    public void copia(Collection<? super T> destinazione) {    // consumatore: super
        destinazione.addAll(contenuti);
    }
}
