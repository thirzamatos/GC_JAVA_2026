package org.example;

public record Produto(String nome, double preco, int quantidade) {
    public Produto {
        if(preco < 0 || quantidade < 0) {
            throw new IllegalArgumentException("Preço e quantidade não podem ser negativos");
        }
    }
}
