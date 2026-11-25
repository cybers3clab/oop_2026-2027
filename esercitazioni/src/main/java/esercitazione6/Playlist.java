package esercitazione6;

import java.util.Iterator;
import java.util.Set;
import java.util.TreeSet;

public interface Playlist extends Iterable<Brano>{
    boolean memorizza(Brano brano);

    default Set<String> artisti(){
        TreeSet<String> set = new TreeSet<>();
        for(Brano brano : this)
            set.add(brano.autore());
        return set;
    }

    void riproduci();
}
