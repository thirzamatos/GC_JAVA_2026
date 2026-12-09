public class Main {
    public static void main(String[] args) {
        Veiculo carro = new Carro("Toyota", "Corolla", 2024);
        Veiculo moto = new Moto("Honda", "CG 160", 2023);
        int distancia = 100;

        System.out.printf("Carro: R$ %.2f%n", carro.calcularCustoViagem(distancia));
        System.out.printf("Moto: R$ %.2f%n", moto.calcularCustoViagem(distancia));
    }
}