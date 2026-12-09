public class Triangulo extends FormaGeometrica{
    private double base;
    private double altura;

    public Triangulo(String cor, double base, double altura) {
        super("Triângulo", cor);
        if(base <= 0 || altura <= 0)
            throw new IllegalArgumentException("Medidas inválidas");

        this.base = base;
        this.altura = altura;
    }

    @Override
    public double calcularArea() {
        return base * altura / 2;
    }
}
