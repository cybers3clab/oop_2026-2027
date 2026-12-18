package esercitazione9;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public class AnalizzatoreLog {

    public List<RichiestaHTTP> leggiLog(File log) throws IOException {
        List<RichiestaHTTP> richieste = new ArrayList<RichiestaHTTP>();
        try (BufferedReader br = new BufferedReader(new FileReader(log, StandardCharsets.UTF_8))) {
            String riga;
            int numeroRiga = 0;
            while ((riga = br.readLine()) != null) {
                numeroRiga++;
                String[] parti = riga.split(";", 4);
                String ipSorgente = parti[0];
                RichiestaHTTP.Metodo metodo = RichiestaHTTP.Metodo.valueOf(parti[1]);
                int returnCode = Integer.parseInt(parti[2]);
                String risorsa =  parti[3];
                RichiestaHTTP r = new RichiestaHTTP(ipSorgente, metodo, returnCode, risorsa);
                richieste.add(r);
            }
        }
        catch (NumberFormatException e) {
            IO.println("Non sono riuscito a fare il parsing di un intero");
        }
        catch (IllegalArgumentException e) {

        }
        return richieste;
    }















//    public static void main(String[] args) {
//        AnalizzatoreLog analizzatore = new AnalizzatoreLog(List.of(new SQLInjection(), new PathTraversal()));
//        File log = new File(args.length > 0 ? args[0] : "/Users/matteolupinacci/projects/university/oop_private/src/esercitazione9/accessi.log");
//        File report = new File("/Users/matteolupinacci/projects/university/oop_private/src/esercitazione9/report.txt");
//
//        try {
//            List<RichiestaHTTP> richieste = analizzatore.carica(log);
//            int sospette = analizzatore.scriviReport(richieste, report);
//            IO.println("Analizzate " + richieste.size() + " richieste, " + sospette + " sospette: dettagli in " + report.getName());
//        } catch (FileNotFoundException e) {
//            IO.println("File non trovato o non accessibile: " + e.getMessage());
//        } catch (FormatoLogException e) {
//            IO.println("Log non valido. " + e.getMessage());
//        } catch (IOException e) {
//            IO.println("Errore di I/O: " + e.getMessage());
//        }
//    }
}
