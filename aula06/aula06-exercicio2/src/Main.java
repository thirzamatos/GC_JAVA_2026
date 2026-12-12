import jdk.swing.interop.SwingInterOpUtils;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite um dia da semana, como SEGUNDA: ");
        String entrada = scanner.nextLine().trim().toUpperCase();

        try{
            DiaDaSemana dia = DiaDaSemana.valueOf(entrada);
            imprimirMensagem(dia);
        } catch (IllegalArgumentException erro) {
            System.out.println("Dia inválido. Use nomes como SEGUNDA ou TERCA");
        }

        scanner.close();
    }

    private static void imprimirMensagem(DiaDaSemana dia) {
        switch(dia) {
            case SEGUNDA:
                System.out.println("Começo de uma nova semana");
                break;

            case TERCA:
            case QUARTA:
            case QUINTA:
                System.out.println("Dia útil de estudos ou trabalho");
                break;

            case SEXTA:
                System.out.println("Quase fim de semana");
                break;

            case SABADO:
            case DOMINGO:
                System.out.println("Fim de semana");
                break;
        }
    }
}