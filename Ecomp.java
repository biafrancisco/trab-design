import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

class Ecomp {

    private MapProjetos p = new MapProjetos();
    private MapEcompers e = new MapEcompers();
    private Map<Integer, Atividade> a = new HashMap<>();
    //private Map<Integer, ItemFiscal> itens = new HashMap<>();
    private Relatorio r;

    public void gerarRelatorio(String tipo) {
        if (tipo.equals("projeto")) {
            System.out.println("Projeto: " + p.buscarProjeto(0).getDataInicio());
            System.out.println("Projeto: " + p.buscarProjeto(0).getPrazo());
            System.out.println("Projeto: " + p.buscarProjeto(0).getDescricao());
            System.out.println("Projeto: " + p.buscarProjeto(0).getContrato());
            System.out.println("Devs:");
            List<Desenvolvedor> devs = p.buscarProjeto(0).getDesenvolvedores();
            devs.forEach(membro -> System.out.println(membro.getNome()));
            System.out.println();
        } else if (tipo.equals("atividade")) {
            System.out.println(a.get(0).getNome());
            System.out.println(a.get(0).getDuracao());
            System.out.println(a.get(0).getLocal());
            System.out.println(a.get(0).getObjetivo());
            System.out.println(a.get(0).getResumo());
            System.out.println("Participantes:");
            List<Participante> parts = a.get(0).getParticipantes();
            parts.forEach(membro -> System.out.println(membro.getNome()));
        }

    }

    public void cadastrarProjeto(String dataInicio, String prazo, String descricao, String contrato) {
        Projeto projeto = new Projeto(dataInicio, prazo, descricao, contrato);
        p.adicionarProjeto(projeto);
    }

    public void cadastrarAtividade(String nome, int duracao, String local, String[] participantes, String objetivo, String resumoAtividade) {
        Atividade atividade = new Atividade(nome, duracao, local, objetivo, resumoAtividade);
        atividade.setNumAtividade(a.size());
        a.put(atividade.getNumAtividade(), atividade);
        for (int i = 0; i < participantes.length; i++) {
            Ecomper membro = e.buscarEcomper(participantes[i]);
            if (membro != null) {
                Participante part = new Participante(membro);
                atividade.vinculaMembroAtividade(part);
            }
        }
    }

    public void cadastrarMembro(String nome, String cpf, String email, String cargo) {
        Ecomper membro = new Ecomper(nome, cpf, email, cargo);
        e.adicionarEcomper(membro);
    }

    public void cadastrarDesenvolvedor(String cpf, int numProjeto) {
        Projeto projeto = p.buscarProjeto(numProjeto);
        if (projeto != null) {
            Ecomper membro = e.buscarEcomper(cpf);
            if (membro != null) {
                Desenvolvedor dev = new Desenvolvedor(membro);
                projeto.adicionarDesenvolvedor(dev);
            }
        }
    }

    // public void selecionarProjeto(int numProjeto) {
    //     Projeto projeto = p.buscarProjeto(numProjeto);
    //     if (projeto != null) {
    //         this.adicionarDesenvolvedor(null);
    //     }
    // }

    // public void adicionarDesenvolvedor(String cpf) {
        
    // }

}