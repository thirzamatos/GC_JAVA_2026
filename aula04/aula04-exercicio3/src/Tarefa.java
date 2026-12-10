public class Tarefa {
    private String titulo;
    private String data;
    private String descricao;

    public Tarefa(String titulo, String data, String descricao) {
        this.titulo = titulo;
        this.data = data;
        this.descricao = descricao;
    }

    public String getTitulo() {
        return titulo;
    }

    @Override
    public String toString() {
        return "Título: " + titulo + "| Data: " + data + "| Descrição: " + descricao;
    }
}
