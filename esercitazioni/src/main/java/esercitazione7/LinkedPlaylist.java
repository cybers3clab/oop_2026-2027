package esercitazione7;

import java.util.Iterator;
import java.util.NoSuchElementException;

public class LinkedPlaylist<T extends ContenutoAudio> implements Playlist<T> {

    private static class Nodo<E> {
        private final E elemento;
        private Nodo<E> succ;

        public Nodo(E elemento) {
            this.elemento = elemento;
        }

        public E getElemento() {
            return elemento;
        }
    }


    private Nodo<T> testa;
    private Nodo<T> coda;
    private int size;

    @Override
    public boolean memorizza(T contenutoAudio) {
        if (contenutoAudio == null) {
            return false;
        }

        Nodo<T> nuovoNodo = new Nodo<>(contenutoAudio);
        if(testa == null)
            testa = nuovoNodo;
        else
            coda.succ = nuovoNodo;

        coda = nuovoNodo;
        size++;
        return true;
    }

    @Override
    public T rimuovi() {
        if (testa == null) {
            throw new NoSuchElementException("Playlist vuota");
        }

        T ret = testa.elemento;
        testa = testa.succ;

        if (testa == null)
            coda = null;

        size --;
        return ret;
    }

    @Override
    public Iterator<T> iterator() {
        return new PlaylistIterator();
    }

    private class PlaylistIterator implements Iterator<T> {
        private Nodo<T> corrente;

        public PlaylistIterator() {
            this.corrente = testa;
        }

        @Override
        public boolean hasNext() {
            return corrente != null;
        }

        @Override
        public T next() {
            if(!hasNext())
                throw new NoSuchElementException();
            T ret = corrente.elemento;
            corrente = corrente.succ;
            return ret;
        }
    }
}
