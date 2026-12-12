package org.example;

public class CalculadoraHipoteca {

    public double calcularParcelaMensal(double principal, double taxaAnual, int prazoAnos) {
        if (principal <= 0) {
            throw new IllegalArgumentException("O valor do empréstimo deve ser positivo.");
        }

        if (taxaAnual < 0) {
            throw new IllegalArgumentException("A taxa não pode ser negativa.");
        }

        if (prazoAnos <= 0) {
            throw new IllegalArgumentException("O prazo deve ser positivo.");
        }

        int quantidadeParcelas = prazoAnos * 12;
        double taxaMensal = taxaAnual / 100 / 12;

        if (taxaMensal == 0) {
            return principal / quantidadeParcelas;
        }

        double fator = Math.pow(1 + taxaMensal, quantidadeParcelas);

        return principal * (taxaMensal * fator) / (fator - 1);
    }
}
