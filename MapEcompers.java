import java.util.HashMap;
import java.util.Map;

class MapEcompers {

    private Map<String, Ecomper> e = new HashMap<>();

    public Ecomper buscarEcomper(String cpf) {
        return e.get(cpf);
    }

    public void adicionarEcomper(Ecomper membro) {
        e.put(membro.getCpf(), membro);
    }

}