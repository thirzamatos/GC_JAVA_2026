public class Impressao {
    private String nome;
    private int numeroPaginas;

    public Impressao(String nome, int numeroPaginas) {
        if(numeroPaginas <= 0) {
            throw new IllegalArgumentException("O número de páginas deve ser positivo");
        }

        this.nome = nome;
        this.numeroPaginas = numeroPaginas;
    }

    @Override
    public String toString() {
        return nome + " (" + numeroPaginas + " páginas)";
    }
}
