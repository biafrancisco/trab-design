import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class Projeto {

    private int numProjeto;
    private String dataInicio;
    private String prazo;
    private String descricao;
    private String contrato;
    private Cliente cliente;
    private List<Desenvolvedor> devs = new ArrayList<>();

    public void setNumProjeto(int numProjeto) { this.numProjeto = numProjeto; }
    public int getNumProjeto() { return this.numProjeto; }

    public void setDataInicio(String dataInicio) { this.dataInicio = dataInicio; }
    public String getDataInicio() { return this.dataInicio; }

    public void setPrazo(String prazo) { this.prazo = prazo; }
    public String getPrazo() { return this.prazo; }

    public void setDescricao(String descricao) { this.descricao = descricao; }
    public String getDescricao() { return this.descricao; }

    public void setContrato(String contrato) { this.contrato = contrato; }
    public String getContrato() { return this.contrato; }

    public void setCliente(Cliente cliente) { this.cliente = cliente; }
    public Cliente getCliente() { return this.cliente; }

    public List<Desenvolvedor> getDesenvolvedores() { return this.devs; }

    public Projeto(String dataInicio, String prazo, String descricao, String contrato, Scanner in) {
        this.setDataInicio(dataInicio);
        this.setPrazo(prazo);
        this.setDescricao(descricao);
        this.setContrato(contrato);

        System.out.println("Dados do cliente");
        System.out.print("Nome: ");
        String nome = in.nextLine();
        
        System.out.print("Email: ");
        String email = in.nextLine();

        System.out.print("CPF ou CNPJ: ");
        String cpf_cnpj = in.nextLine();

        System.out.print("Telefone: ");
        String telefone = in.nextLine();

        System.out.print("Contato: ");
        String contato = in.nextLine();
        
        this.setCliente(new Cliente(nome, email, cpf_cnpj, telefone, contato, this));   
    }

    public void adicionarDesenvolvedor(Desenvolvedor dev) {
        dev.setProjeto(this);
        devs.add(dev);
    }

}