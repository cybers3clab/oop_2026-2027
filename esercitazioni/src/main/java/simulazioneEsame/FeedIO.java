package simulazioneEsame;

import java.io.*;

public class FeedIO {
    public static void salvaFeed(Feed<? extends Contenuto> f, String path) throws IOException {
        try (BufferedWriter out = new BufferedWriter(new FileWriter(path))) {
            for (Contenuto c : f) {
                String tipo = (c instanceof Live) ? "Live" : "Video";
                String riga = tipo + "|" + c.codice().codice() + "|" + c.titolo().titolo() + "|" + c.annoPubblicazione().annoPubblicazione() + "|" + c.categoria().name();
                if (c instanceof Live l) {
                    riga += "|" + l.isIncludeChat();
                }
                out.write(riga);
                out.newLine();
            }
        }
    }

    public static Feed<Contenuto> caricaFeed(String path) throws IOException {
        Feed<Contenuto> feed = new FeedImpl<>();
        try (BufferedReader in = new BufferedReader(new FileReader(path))) {
            String riga;
            while ((riga = in.readLine()) != null) {
                String[] campi = riga.split("\\|");      // '|' va escapato: in una regex significa "oppure"
                Codice codice = new Codice(campi[1]);
                Titolo titolo = new Titolo(campi[2]);
                Anno anno = new Anno(Integer.parseInt(campi[3]));
                Contenuto.Categoria categoria = Contenuto.Categoria.valueOf(campi[4]);

                if (campi[0].equals("Live")) {
                    feed.aggiungi(new Live(codice, titolo, anno, categoria, Boolean.parseBoolean(campi[5])));
                } else {
                    feed.aggiungi(new Video(codice, titolo, anno, categoria));
                }
            }
        }
        return feed;
    }

    public static void pubblica(Feed<? extends Contenuto> f) throws PubblicazioneFallitaException {
        if (f.size() == 0)
            throw new PubblicazioneFallitaException("il feed e' vuoto");
        IO.println("Feed pubblicato: " + f.size() + " contenuti");
    }

    public static void main(String[] args) {
        String path = "feed.txt";

        Feed<Contenuto> feed = new FeedImpl<>();
        feed.aggiungi(new Video(new Codice("SV-842"), new Titolo("Carbonara in 60 secondi"), new Anno(2025), Contenuto.Categoria.FOOD));
        feed.aggiungi(new Live(new Codice("SV-101"), new Titolo("Ripasso di Java"), new Anno(2026), Contenuto.Categoria.STUDY, true));
        feed.aggiungi(new Video(new Codice("SV-317"), new Titolo("Battute da ufficio"), new Anno(2023), Contenuto.Categoria.COMEDY));

        try {
            FeedIO.salvaFeed(feed, path);
            IO.println("Feed salvato in " + path);

            Feed<Contenuto> caricato = FeedIO.caricaFeed(path);
            IO.println("Feed ricaricato: " + caricato.size() + " contenuti");

            FeedIO.pubblica(caricato);

        } catch (FileNotFoundException e) {
            IO.println("File non trovato o non accessibile: " + e.getMessage());
        } catch (IOException e) {
            IO.println("Errore di I/O: " + e.getMessage());
        } catch (PubblicazioneFallitaException e) {
            IO.println("Pubblicazione fallita: " + e.getMessage());
        }
    }
}
