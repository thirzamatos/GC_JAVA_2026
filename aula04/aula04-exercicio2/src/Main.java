import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        int[] numeros = new int[10];

        for(int i = 0; i < numeros.length; i++) {
            numeros[i] = random.nextInt(100) + 1;
        }

        System.out.println("Array gerado: " + Arrays.toString(numeros));
        System.out.print("Digite um número entre 1 e 100: ");
        int procurado = scanner.nextInt();

        boolean encontrado = false;
        for(int numero : numeros) {
            if(numero == procurado) {
                encontrado = true;
                break;
            }
        }

        if(encontrado) {
            System.out.println("Número encontrado no array");
        } else {
            System.out.println("Número não encontrado no array");
        }

        scanner.close();
    }
}