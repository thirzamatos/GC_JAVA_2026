public class Retangulo extends FormaGeometrica{
    private double base;
    private double altura;

    public Retangulo(String cor, double base, double altura) {
        super("Retângulo", cor);
        if (base <= 0 || altura <= 0)
            throw new IllegalArgumentException("Medida inválidas");

        this.base = base;
        this.altura = altura;
    }

    @Override
    public double calcularArea() {
        return base * altura;
    }
}
