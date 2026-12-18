package simulazioneEsame;

import java.time.Year;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public interface Feed<T extends Contenuto> extends Iterable<T> {
    void aggiungi(T contenuto);
    int size(); // aggiunta comoda
    T rimuovi();

    default Contenuto get(int index){
        if (index < 0 || index > size())
            throw new IndexOutOfBoundsException();

        Iterator<T> iterator = iterator();
        int i = 0;
        T Contenuto = null;
        while(iterator.hasNext()){
            Contenuto = iterator.next();
            i++;
            if(i == index)
                break;
        }
        return Contenuto;
    }

    default boolean verificaCreator() {
        Set<Contenuto.Categoria> categorie = new HashSet<>();
        boolean annoOk = false;

        Iterator<T> iterator = iterator();
        while(iterator.hasNext()){
            Contenuto contenuto = iterator.next();
            if (contenuto.annoPubblicazione().annoPubblicazione() >= Year.now().getValue() - 1)
                annoOk = true;
            categorie.add(contenuto.categoria());
        }
        return annoOk && categorie.size() >=2;
    }
}
