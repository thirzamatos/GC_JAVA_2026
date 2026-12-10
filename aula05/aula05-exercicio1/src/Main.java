import java.util.Stack;

public class Main {
    public static void main(String[] args) {
        Stack<Livro> pilha = new Stack<>();

        pilha.push(new Livro("O Hobbit", "Fantasia"));
        pilha.push(new Livro("Clean Code", "Programação"));
        pilha.push(new Livro("Dom Casmurro", "Romance"));
        pilha.push(new Livro("Java Básico", "Programação"));

        System.out.println("Todos os livros da pilha");
        for(Livro livro : pilha) {
            System.out.println(livro);
        }

        String categoriaProcurada = "Programação";
        System.out.println("\nLivros da categoria " + categoriaProcurada + ":");
        for(Livro livro : pilha) {
            if(livro.getCategoria().equalsIgnoreCase(categoriaProcurada)) {
                System.out.println(livro);
            }
        }

        System.out.println("\nRemovendo livros da pilha:");
        while(!pilha.isEmpty()) {
            System.out.println("Removido: " + pilha.pop());
        }

        System.out.println("A pilha está vazia? " + pilha.isEmpty());
    }
}