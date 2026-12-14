package esercitazione8;

import esercitazione7.Brano;
import esercitazione7.ContenutoAudio;
import esercitazione7.Podcast;

import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

public class GestorePlaylist {

    public static void main(String[] args) {
        Playlist<ContenutoAudio> playlist = new LinkedPlaylist<>();
        playlist.memorizza(new Brano(1,"b1", List.of("a1"), "g1",120,"t1"));
        playlist.memorizza(new Brano(2,"b2", List.of("a1","a2"), "g2",100,"t2"));
        playlist.memorizza(new Podcast(3,"p1", List.of("a2"), "g3",600,3));
        playlist.memorizza(new Podcast(4,"p2", List.of("a3","a4"), "g2",800,5));
        playlist.memorizza(new Brano(5,"b3", List.of("a5","a6"), "g4",140,"t3"));

        IO.println("\nUso Iterator");
        Iterator<ContenutoAudio> iterator = playlist.iterator();
        while (iterator.hasNext()) {
            ContenutoAudio c = iterator.next();
            IO.println(c);
        }

        IO.println("\nUso ListIterator");
        ListIterator<ContenutoAudio> listIterator = ((LinkedPlaylist<ContenutoAudio>) playlist).listIterator(2);
        while (listIterator.hasPrevious()) {
            IO.print("Indice: " + listIterator.previousIndex() + "; ");
            ContenutoAudio c = listIterator.previous();
            IO.println(c);
        }
    }
}
