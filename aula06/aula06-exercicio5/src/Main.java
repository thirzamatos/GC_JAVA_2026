import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        try {
            System.out.print("Digite sua idade: ");
            int idade = scanner.nextInt();
            validarIdade(idade);
            System.out.println("Idade válida: " + idade + " anos");
        }catch(InputMismatchException erro) {
            System.out.println("Erro: digite a idade usando números inteiros");
        }catch(IdadeInvalidaException erro) {
            System.out.println("Erro: " + erro.getMessage());
        }finally {
            scanner.close();
        }
    }

    private static void validarIdade(int idade) {
        if(idade < 0 || idade > 150) {
            throw new IdadeInvalidaException("A idade deve ser entre 0 e 150 anos");
        }
    }
}