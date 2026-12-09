import java.util.Scanner;

public class Main {
    public static void main (String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite uma frase: ");
        String texto = scanner.nextLine();
        String textoInvertido = "";

        for (int indice = texto.length() - 1; indice >= 0; indice--) {
            textoInvertido += texto.charAt(indice);
        }

        System.out.println("Texto ao contrário: " + textoInvertido);

        scanner.close();
    }
}