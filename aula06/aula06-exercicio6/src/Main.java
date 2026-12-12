import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ContaBancaria conta = new ContaBancaria(500.00);

        try {
            System.out.printf("Saldo inicial: R$ %.2f%n", conta.obterSaldo());
            System.out.print("Digite o valor do saque: R$");
            double valor = scanner.nextDouble();

            conta.sacar(valor);
            System.out.printf("Saque realizado. Saldo restane: R$ %.2f%n", conta.obterSaldo());
        }catch(InputMismatchException erro) {
            System.out.println("Erro: digite um valor numérico");
        }catch(SaldoInsuficienteException erro) {
            System.out.println("Erro: " + erro.getMessage());
        }catch(IllegalArgumentException erro) {
            System.out.println("Erro: " + erro.getMessage());
        }finally {
            scanner.close();
        }
    }
}