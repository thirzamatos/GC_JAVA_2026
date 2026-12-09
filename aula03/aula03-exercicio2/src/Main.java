import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<FormaGeometrica> formas = new ArrayList<>();

        formas.add(new Retangulo("Azul", 10, 5));
        formas.add(new Circulo("Vermelho", 3));
        formas.add(new Triangulo("Verde", 8, 4));
        formas.add(new Quadrado("Amarelo", 6));
        formas.add(new Losango("Roxo", 10, 6));

        for(FormaGeometrica forma : formas) {
            System.out.printf("Área do %s: %.2f%n", forma.getNome(), forma.calcularArea());
        }
    }
}