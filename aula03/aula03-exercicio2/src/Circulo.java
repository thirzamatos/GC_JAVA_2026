public class Circulo extends FormaGeometrica{
    private double raio;

    public Circulo(String cor, double raio) {
        super("Círculo", cor);
        if(raio <= 0)
            throw new IllegalArgumentException("O raio deve ser positivo");

        this.raio = raio;
    }

    @Override
    public double calcularArea() {
        return Math.PI * raio * raio;
    }
}
