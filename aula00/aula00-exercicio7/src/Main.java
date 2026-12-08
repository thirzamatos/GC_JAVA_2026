import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite sua idade: ");
        int idade = scanner.nextInt();

        System.out.print("Digite seu salário: R$ ");
        double salario = scanner.nextDouble();

        if(idade >= 18 && salario > 2000.00) {
            System.out.println("Você pode comprar um automóvel no consórcio");
        } else {
            System.out.println("Você não atende aos requisitos para comprar um automóvel");
        }

        scanner.close();
    }
}