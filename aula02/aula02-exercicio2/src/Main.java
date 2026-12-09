public class Main {
    public static void main(String[] args) {
        Circulo circulo1 = new Circulo(5.0);
        Circulo circulo2 = new Circulo(0, 0, 3.0);

        System.out.println(circulo1);
        System.out.printf("Diâmetro: %.2f%n", circulo1.calcularDiametro());
        System.out.printf("Área sombreada entre os círculos: %.2f%n", circulo1.calcularAreaSombreada(circulo2));
        System.out.println("Possuem o mesmo raio? " + circulo1.possuiMesmoRaio(circulo2));

        circulo2.definirRaio(5.0);
        System.out.println("Depois de alterar o raio:");
        System.out.println(circulo2);
        System.out.println("Possuem o mesmo raio? " + circulo1.possuiMesmoRaio(circulo2));
    }
}