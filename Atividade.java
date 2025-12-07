import java.util.ArrayList;
import java.util.List;

class Atividade {

    private int numAtividade;
    private String nome;
    private int duracao;
    private String local;
    private String objetivo;
    private String resumo;
    private List<Participante> participantes = new ArrayList<>();

    public void setNumAtividade(int numAtividade) { this.numAtividade = numAtividade; }
    public int getNumAtividade() { return this.numAtividade; }

    public void setNome(String nome) { this.nome = nome; }
    public String getNome() { return this.nome; }

    public void setDuracao(int duracao) { this.duracao = duracao; }
    public int getDuracao() { return this.duracao; }

    public void setLocal(String local) { this.local = local; }
    public String getLocal() { return this.local; }

    public void setObjetivo(String objetivo) { this.objetivo = objetivo; }
    public String getObjetivo() { return this.objetivo; }

    public void setResumo(String resumo) { this.resumo = resumo; }
    public String getResumo() { return this.resumo; }

    public List<Participante> getParticipantes() { return this.participantes; }

    public Atividade(String nome, int duracao, String local, String objetivo, String resumo) {
        this.setNome(nome);
        this.setDuracao(duracao);
        this.setLocal(local);
        this.setObjetivo(objetivo);
        this.setResumo(resumo);
    }

    public void vinculaMembroAtividade(Participante p) {
        p.setAtividade(this);
        participantes.add(p);
    }

    public String relataAtividade() {
        
        String texto = "Nome: " + this.nome + "\n";
        texto += "Duração: " + this.duracao + " minutos\n";
        texto += "Local: " + this.local + "\n";
        texto += "Objetivo: " + this.objetivo + "\n";
        texto += "Resumo: " + this.resumo + "\n";
        texto += "Participantes:\n";

        if (this.participantes.isEmpty()) {
            texto += " - Nenhum participante inscrito.\n";
        } else {
            for (Participante p : this.participantes) {
                texto += " - " + p.getNome() + "\n";
            }
        }

        return texto;
    }
}