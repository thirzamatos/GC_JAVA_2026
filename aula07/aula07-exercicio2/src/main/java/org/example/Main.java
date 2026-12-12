package org.example;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Produto> produtos = List.of(
                new Produto("Arroz", 25.90, 15),
                new Produto("Feijão", 8.50, 20),
                new Produto("Café", 18.90, 8),
                new Produto("Azeite", 35.00, 12)
        );

        Produto maisCaro = produtos.stream().max(java.util.Comparator.comparingDouble(Produto::preco)).orElseThrow();

        double valorTotal = produtos.stream().mapToDouble(produto -> produto.preco() * produto.quantidade()).sum();

        List<Produto> quantidadeMaiorQueDez = produtos.stream().filter(produto -> produto.quantidade() > 10).toList();

        System.out.println("Produto mais caro: " + maisCaro.nome());
        System.out.printf("Preço total do estoque: R$ %.2f%n", valorTotal);
        System.out.println("Produtos com quantidade superior a 10:");

        quantidadeMaiorQueDez.forEach(produto -> System.out.println(produto.nome() + " - " + produto.quantidade()));
    }
}