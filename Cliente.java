class Cliente {
    
    private String nome; 
    private String email; 
    private String cpf_cnpj; 
    private String telefone; 
    private String contato;
    private Projeto projeto;
    
    public void setNome(String nome) { this.nome = nome; }
    public String getNome() { return this.nome; }

    public void setEmail(String email) { this.email = email; }
    public String getEmail() { return this.email; }

    public void setCpf_cnpj(String cpf_cnpj) { this.cpf_cnpj = cpf_cnpj; }
    public String getCpf_cnpj() { return this.cpf_cnpj; }

    public void setTelefone(String telefone) { this.telefone = telefone; }
    public String getTelefone() { return this.telefone; }

    public void setContato(String contato) { this.contato = contato; }
    public String getContato() { return this.contato; }

    public void setProjeto(Projeto projeto) { this.projeto = projeto; }
    public Projeto getProjeto() { return this.projeto; }

    public Cliente(String nome, String email, String cpf_cnpj, String telefone, String contato, Projeto projeto) {
        this.setNome(nome);
        this.setEmail(email);
        this.setCpf_cnpj(cpf_cnpj);
        this.setTelefone(telefone);
        this.setContato(contato);
        this.setProjeto(projeto);
    }
}