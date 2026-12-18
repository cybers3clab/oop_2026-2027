package simulazioneEsame;

import java.time.Year;

public record Anno(int annoPubblicazione) {
    public Anno {
        if (annoPubblicazione < 2010 && annoPubblicazione > Year.now().getValue()) {
            throw new IllegalArgumentException("Anno di pubblicazione non valido");
        }
    }
}
