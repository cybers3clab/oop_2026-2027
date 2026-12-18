package esercitazione9;

import java.util.List;

public class SQLInjection extends CategoriaAttacco{
    private final static List<String> firme = List.of("' OR", "UNION selct", "; DROP");

    public SQLInjection() {
        super("SQL_Injection");
    }

    @Override
    public boolean verifica(String payload) {
        for (String s : firme) {
            if (payload.contains(s))
                return true;
        }
        return false;
    }
}
