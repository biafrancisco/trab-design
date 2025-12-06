import java.util.HashMap;
import java.util.Map;

class MapProjetos {

    private Map<Integer, Projeto> p = new HashMap<>();

    public Projeto buscarProjeto(int numProjeto) {
        return p.get(numProjeto);
    }

    public void adicionarProjeto(Projeto projeto) {
        projeto.setNumProjeto(p.size());
        p.put(projeto.getNumProjeto(), projeto);
    }

}