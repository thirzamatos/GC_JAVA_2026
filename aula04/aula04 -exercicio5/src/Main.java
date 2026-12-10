import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Queue<Impressao> fila = new LinkedList<>();
        int opcao;

        do {
            System.out.println("\n1 - Adicionar documento");
            System.out.println("2 - Imprimir próximo documento");
            System.out.println("3 - Exibir fila");
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");

            opcao = scanner.nextInt();
            scanner.nextLine();

            switch(opcao) {
                case 1:
                    System.out.print("Nome do documento: ");
                    String nome = scanner.nextLine();
                    System.out.print("Número de páginas: ");
                    int paginas = scanner.nextInt();
                    fila.offer(new Impressao(nome, paginas));
                    System.out.println("Documento adicionado à fila");
                    break;

                case 2:
                    Impressao documento = fila.poll();
                    if(documento == null) {
                        System.out.println("A fila está vazia");
                    } else {
                        System.out.println("Imprimindo: " + documento);
                    }
                    break;

                case 3:
                    if(fila.isEmpty()) {
                        System.out.println("A fila está vazia");
                    } else {
                        System.out.println("Fila: " + fila);
                    }
                    break;

                case 0:
                    System.out.println("Programa encerrado");
                    break;

                default:
                    System.out.println("Opção inválida");
            }
        } while(opcao != 0);

        scanner.close();
    }
}