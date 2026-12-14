package esercitazione8;

import esercitazione7.ContenutoAudio;

import java.util.Iterator;
import java.util.ListIterator;
import java.util.NoSuchElementException;

public class LinkedPlaylist<T extends ContenutoAudio> implements Playlist<T> {
    private static class Nodo<E> {
        private final E elemento;
        private Nodo<E> succ;

        public Nodo(E elemento) {
            this.elemento = elemento;
        }
    }

    private Nodo<T> testa;
    private Nodo<T> coda;
    private int size;

    public int size(){
        return size;
    }

    @Override
    public boolean memorizza(T contenutoAudio) {
        // TODO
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
    public boolean rimuovi(T contenutoAudio) {
        // TODO
        if (testa == null)
            return false;

        T ret = testa.elemento;
        testa = testa.succ;

        if (testa == null)
            coda = null;

        size --;
        return true;
    }

    @Override
    public Iterator<T> iterator() {
        return listIterator();
    }

    public ListIterator<T> listIterator() {
        return new PlaylistListIterator(0);
    }

    public ListIterator<T> listIterator(int indice) {
        return new PlaylistListIterator(indice);
    }

    private Nodo<T> predecessore(Nodo<T> nodo) {
        if (nodo == testa)
            return null;
        Nodo<T> corrente = testa;
        while(corrente.succ != nodo)
            corrente = corrente.succ;
        return corrente;
    }

    private class PlaylistListIterator implements ListIterator<T> {
        private Nodo<T> primaDelCursore;
        private Nodo<T> ultimoAttraversato;
        private Nodo<T> precedenteUltimo;
        private int indice;

        public PlaylistListIterator(int indice) {
            if (indice < 0 || indice > size)
                throw new IndexOutOfBoundsException();

            if (indice == 0)
                primaDelCursore = null;
            else if (indice == size)
                primaDelCursore = coda;
            else {
                Nodo<T> corrente = testa;
                for(int i = 0; i < indice -1; i++)
                    corrente = corrente.succ;
                primaDelCursore = corrente;
            }
            this.indice = indice;
        }

        @Override
        public boolean hasNext() {
            return this.indice < size;
        }

        @Override
        public boolean hasPrevious() {
            return this.indice > 0;
        }

        @Override
        public int nextIndex() {
            return indice;
        }

        @Override
        public int previousIndex() {
            return indice -1;
        }

        @Override
        public T next() {
            if (!hasNext())
                throw new NoSuchElementException();
            precedenteUltimo = primaDelCursore;
            // posizione del cursore all'inizio: prossimo elemento è la testa
            if(primaDelCursore == null)
                ultimoAttraversato = testa;
            else
                ultimoAttraversato = primaDelCursore.succ;

            primaDelCursore = ultimoAttraversato;
            indice++;
            return ultimoAttraversato.elemento;
        }

        @Override
        public T previous() {
            if (!hasPrevious())
                throw new NoSuchElementException();
            ultimoAttraversato = primaDelCursore; //restituisco il nodo a sinistra
            primaDelCursore = predecessore(primaDelCursore);
            precedenteUltimo = primaDelCursore;
            indice--;
            return ultimoAttraversato.elemento;
        }

        @Override
        public void remove() {
            throw new UnsupportedOperationException();
        }

        @Override
        public void set(T t) {
            throw new UnsupportedOperationException();
        }

        @Override
        public void add(T t) {
            throw new UnsupportedOperationException();
        }
    }




}
