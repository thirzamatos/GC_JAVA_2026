public class Compra {
    private String nome;
    private String dataValidade;

    public Compra(String nome, String dataValidade) {
        this.nome = nome;
        this.dataValidade = dataValidade;
    }

    public String getNome() {
        return nome;
    }

    @Override
    public String toString() {
        return "Item: " + nome + " | Validade: " + dataValidade;
    }
}
