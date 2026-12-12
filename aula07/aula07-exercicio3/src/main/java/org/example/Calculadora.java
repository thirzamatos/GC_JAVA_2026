package org.example;

public class Calculadora {
    public double adicionar(double a, double b) {
        return a + b;
    }

    public double subtrair(double a, double b) {
        return a - b;
    }

    public double multiplicar(double a, double b) {
        return a * b;
    }

    public double dividir(double a, double b) {
        if(b == 0) {
            throw new ArithmeticException("Não é possível dividir por zero");
        }
        return a / b;
    }

    public double raizQuadrada(double numero) {
        if(numero < 0) {
            throw new IllegalArgumentException("Não existe raiz real de número negativo");
        }
        return Math.sqrt(numero);
    }

    public double potencia(double base, double expoente) {
        return Math.pow(base, expoente);
    }
}
