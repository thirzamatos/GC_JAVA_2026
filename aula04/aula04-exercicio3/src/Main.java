import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Tarefa> tarefas = new ArrayList<>();
        int opcao;

        do {
            System.out.println("\n1 - Adicionar Tarefa");
            System.out.println("2 - Remover tarefa");
            System.out.println("3 - Exibir tarefas");
            System.out.println("0 - Sair");
            System.out.println("Escolha: ");
            opcao = scanner.nextInt();
            scanner.nextLine();

            switch(opcao) {
                case 1:
                    System.out.print("Título: ");
                    String titulo = scanner.nextLine();
                    System.out.println("Data: ");
                    String data = scanner.nextLine();
                    System.out.println("Descrição: ");
                    String descricao = scanner.nextLine();
                    tarefas.add(new Tarefa(titulo, data, descricao));
                    System.out.println("Tarefa adicionada");

                    break;

                case 2:
                    exibirTarefas(tarefas);
                    if(!tarefas.isEmpty()) {
                        System.out.print("Digite o número da tarefa: ");
                        int indice = scanner.nextInt() - 1;
                        if(indice >= 0 && indice < tarefas.size()) {
                            tarefas.remove(indice);
                            System.out.println("Tarefa removida");
                        } else {
                            System.out.println("Número inválido");
                        }
                    }

                    break;

                case 3:
                    exibirTarefas(tarefas);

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

    private static void exibirTarefas(ArrayList<Tarefa> tarefas) {
        if (tarefas.isEmpty()) {
            System.out.println("Nenhuma tarefa cadastrada");
            return;
        }

        for(int i = 0; i < tarefas.size(); i++) {
            System.out.println((i + 1) + " - " + tarefas.get(i));
        }
    }
}