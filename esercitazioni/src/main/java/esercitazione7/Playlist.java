package esercitazione7;

import java.util.Set;
import java.util.TreeSet;

public interface Playlist<T extends ContenutoAudio> extends Iterable<T> {
    boolean memorizza(T contenutoAudio);
    T rimuovi();

    default Set<String> artisti(){
        TreeSet<String> set = new TreeSet<>();
        for(T contenutoAudio : this)
            set.addAll(contenutoAudio.getArtisti());
        return set;
    }
}
