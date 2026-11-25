package esercitazione6;

import java.util.*;

public class Main {
    public static void main(String[] args) {

        Playlist p = new PlaylistImpl();

        p.memorizza(new Brano("Imagine", "Lennon",  "Rock", 183));
        p.memorizza(new Brano("Hey Jude", "Beatles", "Rock", 431));
        p.memorizza(new Brano("So What", "Davis",   "Jazz", 545));
        p.memorizza(new Brano("Take Five", "Brubeck", "Jazz", 324));
        p.memorizza(new Brano("Blue in Green","Davis",   "Jazz", 337));

        IO.println(p);

        IO.println("\nArtisti: " + p.artisti());

        IO.println();
        p.riproduci();
    }
}