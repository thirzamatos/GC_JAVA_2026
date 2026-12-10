import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Compra> compras = new ArrayList<>();
        int opcao;

        do{
            System.out.println("\n1 - Adicionar item");
            System.out.println("2 - Remover item");
            System.out.println("3 - Exibir lista");
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");
            opcao = scanner.nextInt();
            scanner.nextLine();

            switch(opcao) {
                case 1:
                    System.out.print("Nome do item: ");
                    String nome = scanner.nextLine();
                    System.out.print("Data de validade: ");
                    String validade = scanner.nextLine();

                    compras.add(new Compra(nome, validade));
                    System.out.println("Item adicionado");
                    break;

                case 2:
                    exibirCompras(compras);
                    if(!compras.isEmpty()) {
                        System.out.print("Digite o número do item: ");
                        int indice = scanner.nextInt() - 1;

                        if(indice >= 0 && indice < compras.size()) {
                            compras.remove(indice);
                            System.out.println("Item removido");
                        } else {
                            System.out.println("Número inválido");
                        }
                    }
                    break;

                case 3:
                    exibirCompras(compras);
                    break;

                case 0:
                    System.out.println("Programa encerrado");
                    break;

                default:
                    System.out.println("Opção inválida");
            }
        } while (opcao != 0);

        scanner.close();
    }

    private static void exibirCompras(ArrayList<Compra> compras) {
        if(compras.isEmpty()) {
            System.out.println("A lista está vazia");
            return;
        }

        for(int i = 0; i < compras.size(); i++) {
            System.out.println((i + 1) + " - " + compras.get(i));
        }
    }
}