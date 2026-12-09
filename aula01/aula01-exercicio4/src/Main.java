import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String continuar;

        do {
            System.out.print("Digite o primeiro número: ");
            double num1 = scanner.nextDouble();

            System.out.print("Digite o segundo número: ");
            double num2 = scanner.nextDouble();

            System.out.println("Escolha uma operação:");
            System.out.println("+ -> Adição");
            System.out.println("- -> Subtração");
            System.out.println("* -> Multiplicação");
            System.out.println("/ -> Divisão");
            System.out.print("Operação: ");
            char operacao = scanner.next().charAt(0);

            switch(operacao) {
                case '+':
                    System.out.println("Resultado: " + (num1 + num2));
                    break;

                case '-':
                    System.out.println("Resultado: " + (num1 - num2));
                    break;

                case '*':
                    System.out.println("Resultado: " + (num1 * num2));
                    break;

                case '/':
                    if (num2 == 0) {
                        System.out.println("Não é possível dividir por zero.");
                    } else {
                        System.out.println("Resultado: " + (num1 / num2));
                    }
                    break;

                default:
                    System.out.println("Operação inválida");
            }

            System.out.println("Deseja continuar? Digite n para sair");
            continuar = scanner.next();

        } while (!continuar.equalsIgnoreCase("n"));

        System.out.println("Calculadora encerrada.");
        scanner.close();
    }
}