import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        final int NUMERO_SECRETO = 300000;
        int palpite;

        System.out.println("Leônidas que saber quantos inimigos irão enfrentar.");

        do {
            System.out.print("Digite seu palpite: ");
            palpite = scanner.nextInt();

            if(palpite < NUMERO_SECRETO) {
                System.out.println("Mais");
            } else if (palpite > NUMERO_SECRETO) {
                System.out.println("Menos");
            } else {
                System.out.println("Acertou");
            }
        } while (palpite != NUMERO_SECRETO);

        scanner.close();
    }
}