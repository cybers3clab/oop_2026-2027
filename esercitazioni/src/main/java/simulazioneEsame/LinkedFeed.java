package simulazioneEsame;

import java.util.Iterator;
import java.util.NoSuchElementException;

public class LinkedFeed<T extends Contenuto> extends FeedAbstract<T>{
    private static class Nodo<E> {
        private E elemento;
        private Nodo<E> succ;

        public Nodo(E elemento) {
            this.elemento = elemento;
        }
    }

    private Nodo<T> testa;
    private Nodo<T> coda;
    private int size;

    public LinkedFeed() {
        this.testa = null;
        this.coda = null;
        this.size = 0;
    }

    @Override
    public void aggiungi(T contenuto) {
        if (contenuto == null) {
            throw new IllegalArgumentException("Contenuto da aggiungere non valido");
        }
        Nodo<T> nuovo = new Nodo<>(contenuto);
        if (testa == null)
            testa = coda = nuovo;
        else {
            coda.succ = nuovo; // aggancio in fondo
            coda = nuovo;
        }
        size++;
    }

    @Override
    public int size() {
        return this.size;
    }

    @Override
    public T rimuovi() {
        if (testa == null)
            throw new NoSuchElementException();

        T valore = testa.elemento;
        testa = testa.succ;
        if (testa == null)
            coda = null;  // era l'ultimo
        size--;
        return valore;
    }

    @Override
    public Iterator<T> iterator() {
        return new FeedIterator();
    }

    private class FeedIterator implements Iterator<T> {
        private Nodo<T> corrente = testa;

        @Override
        public boolean hasNext() {
            return corrente != null;
        }

        @Override
        public T next() {
            if (!hasNext())
                throw new NoSuchElementException();
            T valore = corrente.elemento;
            corrente = corrente.succ;
            return valore;
        }
    }
}
