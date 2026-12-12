import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        try {
            System.out.print("Digite o primeiro número inteiro: ");
            int primeiro = scanner.nextInt();

            System.out.print("Digite o segundo número inteiro: ");
            int segundo = scanner.nextInt();

            System.out.println("Primeiro número: " + primeiro);
            System.out.println("Segundo número: " + segundo);
        } catch(InputMismatchException erro) {
            System.out.println("Erro: digite somente números inteiros");
        } finally {
            scanner.close();
        }
    }
}