class Participante extends Ecomper {

    private Atividade atividade;

    public void setAtividade(Atividade atividade) { this.atividade = atividade; }
    public Atividade getAtividade() { return this.atividade; }

    public Participante(String nome, String cpf, String email, String cargo) {
        super(nome, cpf, email, cargo);
    }

    public Participante(Ecomper ecomperOriginal) {
        super(ecomperOriginal.getNome(), 
              ecomperOriginal.getCpf(), 
              ecomperOriginal.getEmail(), 
              ecomperOriginal.getCargo());
    }

}