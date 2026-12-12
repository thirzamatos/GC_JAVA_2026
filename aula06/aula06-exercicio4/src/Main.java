import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Calculadora calculadora = new Calculadora();

        try{
            System.out.print("Digite o primeiro número inteiro: ");
            int primeiro = scanner.nextInt();

            System.out.print("Digite o segundo número inteiro: ");
            int segundo = scanner.nextInt();
            scanner.nextLine();

            System.out.println("Escolha: ADICIONAR, SUBTRAIR, MULTIPLICAR ou DIVIDIR");
            System.out.print("Operação: ");
            String entrada = scanner.nextLine().trim().toUpperCase();
            Operacao operacao = Operacao.valueOf(entrada);

            int resultado = calculadora.calcular(operacao, primeiro, segundo);
            System.out.println("Resultado: " + resultado);
        }catch(InputMismatchException erro) {
            System.out.println("Erro: digite somente números inteiros");
        }catch(IllegalArgumentException erro) {
            System.out.println("Erro: operação inválida");
        }catch(ArithmeticException erro) {
            System.out.println("Erro: " +erro.getMessage());
        }finally {
            scanner.close();
        }
    }
}