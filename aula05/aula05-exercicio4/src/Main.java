import java.util.LinkedHashMap;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        LinkedHashMap<String, Double> produtos = new LinkedHashMap<>();

        produtos.put("Arroz", 25.90);
        produtos.put("Feijão", 8.50);
        produtos.put("Macarrão", 5.75);
        produtos.put("Café", 18.90);

        System.out.println("Produtos na ordem de inserção:");
        for(Map.Entry<String, Double> produto : produtos.entrySet()) {
            System.out.printf("Produto: %s | Preço: R$ %.2f%n", produto.getKey(), produto.getValue());
        }
    }
}