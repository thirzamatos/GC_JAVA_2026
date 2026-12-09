public class Circulo {
    private double raio;
    private final double x;
    private final double y;

    public Circulo(double raio) {
        this(0, 0, raio);
    }

    public Circulo(double x, double y, double raio) {
        validarRaio(raio);
        this.x = x;
        this.y = y;
        this.raio = raio;
    }

    public double calcularArea() {
        return Math.PI * raio * raio;
    }

    public double calcularCircunferencia() {
        return 2 * Math.PI * raio;
    }

    public double calcularDiametro() {
        return 2 * raio;
    }

    public void definirRaio(double novoRaio) {
        validarRaio(novoRaio);
        raio = novoRaio;
    }

    public double calcularAreaSombreada(Circulo outro) {
        if(outro == null) {
            throw new IllegalArgumentException("O outro círculo é obrigatório");
        }

        if(x != outro.x || y != outro.y) {
            throw new IllegalArgumentException("Os círculos precisam ser concêntricos");
        }

        double raioMaior = Math.max(raio, outro.raio);
        double raioMenor= Math.min(raio, outro.raio);

        return Math.PI * (raioMaior * raioMaior - raioMenor * raioMenor);
    }

    public boolean possuiMesmoRaio(Circulo outro) {
        if(outro == null) {
            return false;
        }

        return Double.compare(raio, outro.raio) == 0;
    }

    public double getRaio() {
        return raio;
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    @Override
    public String toString() {
        return String.format("Círculo {centro=(%.2f), raio=%.2f, área=%.2f, circunferência=%.2f}", x, y, raio, calcularArea(), calcularCircunferencia());
    }

    private static void validarRaio(double raio) {
        if(raio <= 0) {
            throw new IllegalArgumentException("O raio deve ser positivo");
        }
    }
}
