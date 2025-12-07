import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

class Relatorio {
    
    public void gerarArquivo(String tipo, String dados) {
        
        String nomeArquivo = "relatorio_" + tipo + ".txt";

        try (FileWriter arq = new FileWriter(nomeArquivo);
            PrintWriter gravarArq = new PrintWriter(arq)) {

            gravarArq.print(dados);
            
            System.out.println("Sucesso! Os dados foram salvos em: " + nomeArquivo);

        } catch (IOException e) {
            System.err.println("Erro ao salvar arquivo: " + e.getMessage());
        }
    }

}