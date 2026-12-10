import java.util.LinkedList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        LinkedList<Reserva> reservas = new LinkedList<>();
        int opcao;

        do{
            System.out.println("\n1 - Fazer reserva");
            System.out.println("2 - Cancelar reserva");
            System.out.println("3 - Exibir reservas");
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");

            opcao = scanner.nextInt();
            scanner.nextLine();

            switch(opcao) {
                case 1:
                    System.out.print("Nome: ");
                    String nome = scanner.nextLine();
                    System.out.print("Local do voo: ");
                    String local = scanner.nextLine();
                    System.out.print("CPF: ");
                    String cpf = scanner.nextLine();
                    System.out.print("Data de entrada: ");
                    String entrada = scanner.nextLine();
                    System.out.print("Data de saída: ");
                    String saida = scanner.nextLine();

                    reservas.add(new Reserva(nome, local, cpf, entrada, saida));
                    System.out.println("Reserva realizada");
                    break;

                case 2:
                    System.out.print("Digite o CPF da reserva: ");
                    String cpfCancelamento = scanner.nextLine();
                    boolean removida = reservas.removeIf(
                            reserva -> reserva.getCpf().equals(cpfCancelamento)
                    );
                    System.out.println(removida ? "Reserva cancelada" : "Reserva não encontrada");
                    break;

                case 3:
                    if(reservas.isEmpty()) {
                        System.out.println("Nenhuma reserva cadastrada");
                    } else {
                        for(int i = 0; i < reservas.size(); i++) {
                            System.out.println((i + 1) + " - " + reservas.get(i));
                        }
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