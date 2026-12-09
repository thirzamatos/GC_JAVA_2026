public class Moto extends Veiculo{
    public Moto(String marca, String modelo, int ano) {
        super(marca, modelo, ano);
    }

    @Override
    public double calcularCustoViagem(int distancia) {
        if(distancia < 0) {
            throw new IllegalArgumentException("A distância não pode ser negativa");
        }
        return distancia * 0.15;
    }
}
