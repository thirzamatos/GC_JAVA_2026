import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("FILA PRIORITÁRIA");
        System.out.println("1 - Gestante");
        System.out.println("2 - Idosa");
        System.out.println("3 - PCD");
        System.out.println("4 - NDA");

        System.out.print("Escola uma opção: ");
        int opcao = scanner.nextInt();

        switch(opcao) {
            case 1:
                System.out.println("Você tem direito à fila prioritária");
                break;

            case 2:
                System.out.println("Você tem direito à fila prioritária");
                break;

            case 3:
                System.out.println("Você tem direito à fila prioritária");
                break;

            case 4:
                System.out.println("Você não tem direito à fila prioritária");
                break;

            default:
                System.out.println("Opção inválida");
        }

        scanner.close();
    }
}