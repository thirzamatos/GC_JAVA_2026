import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite a hora: ");
        int hora = scanner.nextInt();

        System.out.print("Digite os minutos: ");
        int minuto = scanner.nextInt();

        System.out.print("Digite os segundos: ");
        int segundo = scanner.nextInt();

        if(hora < 0 || hora > 23 || minuto < 0 || minuto > 59 || segundo < 0 || segundo > 59) {
            System.out.println("Horário inválido");
        } else {
            int segundosAPartirMeiaNoite = hora * 3600 + minuto * 60 + segundo;

            int segundosNoDia = 24 * 60 * 60;

            int segundosAteMeiaNoite = segundosNoDia - segundosAPartirMeiaNoite;

            System.out.println("Segundos desde a meia noite: " + segundosAPartirMeiaNoite);
        }
    }
}