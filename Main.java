class Main {

    public static void main(String[] args) {

        Ecomp empresa = new Ecomp();

        empresa.cadastrarMembro("bia", "123", "bia@gmail.com", "algum");
        empresa.cadastrarMembro("manu", "456", "manu@gmail.com", "outro");
        empresa.cadastrarMembro("madu", "789", "madu@gmail.com", "nenhum");

        empresa.cadastrarProjeto("hoje", "amanhã", "trab de design", "n tem");

        empresa.cadastrarDesenvolvedor("123", 0);
        empresa.cadastrarDesenvolvedor("789", 0);

        empresa.gerarRelatorio("projeto");

        String[] cpfs = {"123", "456"};
        empresa.cadastrarAtividade("churras", 10, "casa da bia", cpfs, "confraternização", "festa");
    
        empresa.gerarRelatorio("atividade");
    



    }
}
