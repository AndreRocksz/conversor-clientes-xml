import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class LeitorArquivo {

    public List<Cliente> lerClientes(String caminho)
            throws IOException {

        List<Cliente> clientes = new ArrayList<>();

        try (BufferedReader leitor = Files.newBufferedReader(Path.of(caminho))) {

            String linha;
            int numeroLinhas = 0;

            while ((linha = leitor.readLine()) != null) {

                numeroLinhas++;

                if(linha.isBlank()) {
                    continue;
                }

                String[] dados = linha.split(";", -1);

                if(dados.length != 3) {
                    System.out.println("Estrutura invalida na linha: " + numeroLinhas);
                    continue;
                }

                try {
                    int id  = Integer.parseInt(dados[0].trim());
                    String nome = dados[1].trim();
                    String email = dados[2].trim();

                    if (id <= 0 || nome.isBlank() || email.isBlank()) {
                        System.out.println("Dados invalidos na linha: " + numeroLinhas);
                        continue;
                    }

                    Cliente cliente = new Cliente(id, nome, email);

                    clientes.add(cliente);
                } catch (NumberFormatException e) {
                    System.out.println("ID invalido na linha: " + numeroLinhas);
                }
            }
        }
        return clientes;
    }
}
