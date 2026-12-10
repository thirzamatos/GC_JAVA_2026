import java.util.HashMap;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        HashMap<String, Integer> pessoas = new HashMap<>();

        pessoas.put("Ana", 25);
        pessoas.put("Bruno", 67);
        pessoas.put("Carla", 72);
        pessoas.put("Jean", 40);
        pessoas.put("Diego", 41);
        pessoas.put("Elza", 60);

        String nomeProcurado = "Bruno";
        Integer idade = pessoas.get(nomeProcurado);

        if(idade != null) {
            System.out.println(nomeProcurado + " tem " + idade + " anos");
        } else {
            System.out.println("Nome não encontrado no mapa");
        }

        System.out.println("\nPessoas na terceira idade: ");
        imprimirTerceiraIdade(pessoas);
    }

    public static void imprimirTerceiraIdade(Map<String, Integer> pessoas) {
        for(Map.Entry<String, Integer> pessoa : pessoas.entrySet()) {
            if(pessoa.getValue() >= 60) {
                System.out.println(pessoa.getKey() + " - " + pessoa.getValue() + " anos");
            }
        }
    }
}