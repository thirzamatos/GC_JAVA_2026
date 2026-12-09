public class Quadrado extends FormaGeometrica{
    private double lado;

    public Quadrado(String cor, double lado) {
        super("Quadrado", cor);
        if (lado <= 0)
            throw new IllegalArgumentException("O lado deve ser positivo");

        this.lado = lado;
    }

    @Override
    public double calcularArea() {
        return lado * lado;
    }
}
