import java.util.TreeMap;

public class Main {
    public static void main(String[] args) {
        TreeMap<String, Contato> agenda = new TreeMap<>();

        adicionar(agenda, new Contato("Ana", "99999-1111", "Rua A, 10", "Norte"));
        adicionar(agenda, new Contato("Bruno", "99999-2222", "Rua B, 20", "Sul"));
        adicionar(agenda, new Contato("Carla", "99999-3333", "Rua C, 30", "Centro"));
        adicionar(agenda, new Contato("Diego", "99999-4444", "Rua D, 40", "Leste"));
        adicionar(agenda, new Contato("Elza", "99999-5555", "Rua E, 50", "Oeste"));

        System.out.println("Agenda em ordem alfabética");
        for(Contato contato : agenda.values()) {
            System.out.println(contato);
        }

        String localidadeProcurada = "Centro";
        System.out.println("\nContatos da Localidade " + localidadeProcurada + ":");
        for(Contato contato : agenda.values()) {
            if(contato.getLocalidade().equalsIgnoreCase(localidadeProcurada)) {
                System.out.println(contato);
            }
        }
    }

    private static void adicionar(TreeMap<String, Contato> agenda, Contato contato) {
        agenda.put(contato.getNome(), contato);
    }
}