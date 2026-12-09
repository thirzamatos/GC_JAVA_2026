public abstract class FormaGeometrica {
    protected String nome;
    protected String cor;

    public FormaGeometrica(String nome, String cor) {
        this.nome = nome;
        this.cor = cor;
    }

    public abstract double calcularArea();

    public String getNome() {
        return nome;
    }
}
