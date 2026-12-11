import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class EscritorArquivo {

    public String gerarXML(List<Cliente> clientes) {

        StringBuilder xml = new StringBuilder();

        xml.append("<?xml version=\"1.0\" encoding=\"UTF-8\"?>\n");
        xml.append("<clientes>\n");

        for (Cliente cliente : clientes) {
            xml.append(cliente.toXML().indent(4));
        }

        xml.append("<clientes>\n");

        return xml.toString();
    }

    public void escreverXML(String caminho, String xml)
            throws IOException {

        try (BufferedWriter escritor = Files.newBufferedWriter(Path.of(caminho))) {

            escritor.write(xml);

        }
    }
}
