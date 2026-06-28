import java.util.ArrayList;
import java.util.List;

public class Historico {

    private List<String> registros = new ArrayList<>();

    public void adicionar(String registro) {
        registros.add(registro);
    }

    public void exibir() {
        if (registros.isEmpty()) {
            System.out.println("  Nenhum calculo registrado ainda.");
            return;
        }
        for (String r : registros) {
            System.out.println("  -> " + r);
        }
    }

    public int total() { return registros.size(); }
}
