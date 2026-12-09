public class Losango extends FormaGeometrica{
    private double diagonalMaior;
    private double diagonalMenor;

    public Losango(String cor, double diagonalMaior, double diagonalMenor) {
        super("Losango", cor);
        if(diagonalMaior <= 0 || diagonalMenor <= 0)
            throw new IllegalArgumentException("Diagonais inválidas");

        this.diagonalMaior = diagonalMaior;
        this.diagonalMenor = diagonalMenor;
    }

    @Override
    public double calcularArea() {
        return diagonalMaior * diagonalMenor;
    }
}
