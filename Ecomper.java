class Ecomper {
    
    private String nome;
    private String cpf;
    private String email;
    private String cargo;

    public void setNome(String nome) { this.nome = nome; }
    public String getNome() { return this.nome; }

    public void setCpf(String cpf) { this.cpf = cpf; }
    public String getCpf() { return this.cpf; }

    public void setEmail(String email) { this.email = email; }
    public String getEmail() { return this.email; }
    
    public void setCargo(String cargo) { this.cargo = cargo; }
    public String getCargo() { return this.cargo; }

    public Ecomper(String nome, String cpf, String email, String cargo) {
        this.setNome(nome);
        this.setCpf(cpf);
        this.setEmail(email);
        this.setCargo(cargo);
    }

}