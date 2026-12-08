import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        final double SALARIO_MINIMO = 1320.00;

        System.out.print("Digite o seu salário: R$");
        double salario = scanner.nextDouble();

        double quantidadeSalarios = salario / SALARIO_MINIMO;

        System.out.printf("Você recebe %.2f salário(s) mínimo(s).%n", quantidadeSalarios);

        scanner.close();
    }
}