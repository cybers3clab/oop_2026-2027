package simulazioneEsame;

import java.util.Iterator;
import java.util.Objects;
import java.util.StringJoiner;

public abstract class FeedAbstract<T extends Contenuto> implements Feed<T> {

    @Override
    public final boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof FeedAbstract)) return false;   // qualsiasi Feed, non solo la stessa classe
        Iterator<T> i1 = this.iterator();
        FeedAbstract<?> f2 = (FeedAbstract<?>) o; // quando converti un Object in un tipo generico, puoi verificare solo la classe, non il parametro di tipo
        Iterator<?> i2 = f2.iterator();
        while (i1.hasNext() && i2.hasNext()) {
            if (!i1.next().equals(i2.next()))
                return false;
        }
        return !i1.hasNext() && !i2.hasNext();          // stessa lunghezza
    }

    @Override
    public final int hashCode() {
        int h = 1;
        for (T c : this)
            h = 31 * h + Objects.hashCode(c);
        return h;
    }

    @Override
    public String toString() {
        StringJoiner sj = new StringJoiner(", ", "[", "]");
        for (T c : this)
            sj.add(String.valueOf(c));
        return sj.toString();
    }
}
