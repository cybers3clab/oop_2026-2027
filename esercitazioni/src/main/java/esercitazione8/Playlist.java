package esercitazione8;

import esercitazione7.ContenutoAudio;

import java.util.Set;
import java.util.TreeSet;

public interface Playlist<T extends ContenutoAudio> extends Iterable<T> {
    boolean memorizza(T contenutoAudio);
    boolean rimuovi(T contenutoAudio);

    default Set<String> artisti(){
        TreeSet<String> set = new TreeSet<>();
        for(T contenutoAudio : this)
            set.addAll(contenutoAudio.getArtisti());
        return set;
    }
}
