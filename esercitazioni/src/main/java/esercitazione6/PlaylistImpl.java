package esercitazione6;

import java.util.*;

public class PlaylistImpl implements Playlist{

    private class IteratoreInverso implements Iterator<Brano> {
        private int posizione = playlist.size() - 1;

        @Override
        public boolean hasNext() {
            return posizione >= 0;
        }

        @Override
        public Brano next() {
            if (!hasNext())
                throw new NoSuchElementException();
            Brano ret = playlist.get(posizione);
            posizione--;
            return ret;
        }
    }

    private final List<Brano> playlist;

    public PlaylistImpl(){
        playlist = new ArrayList<Brano>();
    }

    public PlaylistImpl(List<Brano> playlist){
        this.playlist = new ArrayList<>(playlist);
    }

    public List<Brano> getPlaylist(){
        return Collections.unmodifiableList(playlist);
    }

    @Override
    public Iterator<Brano> iterator(){
        return playlist.iterator();
    }

    @Override
    public String toString() {
        return "Playlist{" +
                "brani=" + playlist +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (o == this) return true;
        if (o == null || getClass() != o.getClass()) return false;
        PlaylistImpl that = (PlaylistImpl) o;
        return this.playlist.equals(that.playlist);
    }

    @Override
    public int hashCode() {
        return this.playlist.hashCode();
    }


    @Override
    public boolean memorizza(Brano brano){
        return this.playlist.add(brano);
    }

//    @Override
//    public Set<String> artisti(){
//        TreeSet<String> set = new TreeSet<>();
//        for(Brano brano : playlist){
//            set.add(brano.autore());
//        }
//        return set;
//    }

    public void riproduci(){
        for (Brano brano : playlist)
            IO.println(String.format("Riproduco brano: [%s]",  brano.titolo()));
        IO.println("PLAYLIST RIPRODOTTA");
    }

    public Iterator<Brano> riproduzioneAlContrario() {
        return new IteratoreInverso();
    }

    public Iterable<Brano> riproduzioneAlContrario2() {
        return () -> new IteratoreInverso();
    }
}
