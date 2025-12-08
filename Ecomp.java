import java.util.HashMap;
import java.util.Map;

class Ecomp {

    private Map<Integer, Projeto> p = new HashMap<>();
    private Map<String, Ecomper> e = new HashMap<>();
    private Map<Integer, Atividade> a = new HashMap<>();
    private Map<Integer, ItemFiscal> itens = new HashMap<>();
    private Relatorio r = new Relatorio();

    public void gerarRelatorio(String tipo) {
        String dados = "";
        if (tipo.equals("prestconta")) {
            dados = "Relatório de Pestação de Contas\n\n";
            for (Map.Entry<Integer, ItemFiscal> par : itens.entrySet()) {
                ItemFiscal item = par.getValue();
                dados += item.relataItemFiscal() + "\n";
            }
        } else if (tipo.equals("atividade")) {
            dados = "Relatório de Atividades\n\n";
            for (Map.Entry<Integer, Atividade> par : a.entrySet()) {
                Atividade atv = par.getValue();
                dados += atv.relataAtividade() + "\n";
            }
        } else {
            System.out.println("Tipo inexistente!\n");
            return;
        }
        
        r.gerarArquivo(tipo, dados);
    }

    public void cadastrarProjeto(String dataInicio, String prazo, String descricao, String contrato) {
        Projeto projeto = new Projeto(dataInicio, prazo, descricao, contrato);
        this.adicionarProjeto(projeto);
    }

    public void cadastrarAtividade(String nome, int duracao, String local, String[] participantes, String objetivo, String resumoAtividade) {
        Atividade atividade = new Atividade(nome, duracao, local, objetivo, resumoAtividade);
        atividade.setNumAtividade(a.size());
        a.put(atividade.getNumAtividade(), atividade);
        for (int i = 0; i < participantes.length; i++) {
            Ecomper membro = this.buscarEcomper(participantes[i]);
            if (membro != null) {
                Participante part = new Participante(membro);
                atividade.vinculaMembroAtividade(part);
            }
        }
    }

    public void cadastrarMembro(String nome, String cpf, String email, String cargo) {
        Ecomper membro = new Ecomper(nome, cpf, email, cargo);
        this.adicionarEcomper(membro);
    }

    public void cadastrarDesenvolvedor(String cpf, int numProjeto) {
        Projeto projeto = this.buscarProjeto(numProjeto);
        if (projeto != null) {
            Ecomper membro = this.buscarEcomper(cpf);
            if (membro != null) {
                Desenvolvedor dev = new Desenvolvedor(membro);
                projeto.adicionarDesenvolvedor(dev);
            }
        }
    }

    // funções dos Maps
    public Ecomper buscarEcomper(String cpf) {
        return e.get(cpf);
    }

    public void adicionarEcomper(Ecomper membro) {
        e.put(membro.getCpf(), membro);
    }

    public Projeto buscarProjeto(int numProjeto) {
        return p.get(numProjeto);
    }

    public void adicionarProjeto(Projeto projeto) {
        projeto.setNumProjeto(p.size());
        p.put(projeto.getNumProjeto(), projeto);
    }

    public void cadastrarItemFiscal(String data, float valor, String tipo) {
        ItemFiscal item = new ItemFiscal();
        item.setData(data);
        item.setValor(valor);
        item.setTipo(tipo);

        // chave = tamanho atual do mapa
        int id = itens.size();
        itens.put(id, item);
}


}
