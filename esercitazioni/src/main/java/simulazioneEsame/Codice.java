package simulazioneEsame;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public record Codice(String codice) {
    private static final Pattern ID = Pattern.compile("^SV-\\d{3}");

    public Codice{
        if (codice == null || !ID.matcher(codice.trim()).matches())
            throw new IllegalArgumentException("Codice identificativo del Contenuto non valido");
    }
}
