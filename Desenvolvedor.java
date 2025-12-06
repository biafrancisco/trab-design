class Desenvolvedor extends Ecomper {

    private Projeto projeto;

    public void setProjeto(Projeto projeto) { this.projeto = projeto; }
    public Projeto getProjeto() { return this.projeto; }

    public Desenvolvedor(String nome, String cpf, String email, String cargo) {
        super(nome, cpf, email, cargo);
    }
    
    public Desenvolvedor(Ecomper ecomperOriginal) {
        super(ecomperOriginal.getNome(), 
              ecomperOriginal.getCpf(), 
              ecomperOriginal.getEmail(), 
              ecomperOriginal.getCargo());
    }
}