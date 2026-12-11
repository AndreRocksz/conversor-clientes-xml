import java.io.IOException;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        LeitorArquivo leitor  = new LeitorArquivo();
        EscritorArquivo escritor = new EscritorArquivo();

        String arquivoEntrada = "dados/clientes.txt";
        String arquivoSaida =  "dados/clientes.xml";

        try {
            List<Cliente> clientes = leitor.lerClientes(arquivoEntrada);

            String xml = escritor.gerarXML(clientes);

            System.out.println("=== CLIENTES EM XML ===\n");

            System.out.println(xml);

            escritor.escreverXML(arquivoSaida, xml);

            System.out.println("Total de clientes importados: " + clientes.size());

            System.out.println("Arquivo gerado com sucesso!");

        } catch (IOException e) {
            System.out.println("Erro na manipulação do arquivo: " + e.getMessage());
        }
    }
}
