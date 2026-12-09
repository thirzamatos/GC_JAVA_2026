import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite o início do intervalo: ");
        int inicio = scanner.nextInt();

        System.out.print("Digite o fim do intervalo: ");
        int fim = scanner.nextInt();

        if(inicio > fim) {
            int temporario = inicio;
            inicio = fim;
            fim = temporario;
        }

        System.out.println("Números primos no intervalo:");

        for (int numero = inicio; numero <= fim; numero++) {
            if(ePrimo(numero)) {
                System.out.println(numero);
            }
        }

        scanner.close();
    }

    public static boolean ePrimo(int numero) {
        if (numero < 2) {
            return false;
        }

        for (int divisor = 2; divisor < numero; divisor++) {
            if (numero % divisor == 0) {
                return false;
            }
        }

        return true;
    }
}