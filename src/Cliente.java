public class Cliente {

    private final int id;
    private final String nome;
    private final String email;

    public Cliente(int id, String nome, String email) {
        this.id = id;
        this.nome = nome;
        this.email = email;
    }

    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getEmail() {
        return email;
    }

    public String toXML() {
        return """
                <cliente>
                    <id>%d</id>
                    <nome>%s</nome>
                    <email>%s</email>
                </cliente>
                """.formatted(id,
                escaparXML(nome),
                escaparXML(email)
        );
    }

    private String escaparXML(String texto) {
        return texto.replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;")
                .replace("\"", "&quot;")
                .replace("'", "&apos;");
    }
}
