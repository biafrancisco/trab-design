class ItemFiscal {

    private String data;
    private float valor;
    private String tipo;

    public void setData(String data) { this.data = data; }
    public String getData() { return this.data; }

    public void setValor(float valor) { this.valor = valor; }
    public float getValor() { return this.valor; }

    public void setTipo(String tipo) { this.tipo = tipo; }
    public String getTipo() { return this.tipo; }

    public String relataItemFiscal() {
        
        String texto = "Data: " + this.getData() + "\n";
        texto += "Valor: " + this.getValor() + "\n";
        texto += "Tipo: " + this.getTipo() + "\n";

        return texto;
    }

    public ItemFiscal(String data, float valor, String tipo) {
        this.setData(data);
        this.setValor(valor);
        this.setTipo(tipo);
    }

}