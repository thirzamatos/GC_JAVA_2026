package org.example;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

import static java.util.Map.Entry.comparingByValue;

public class Main {
    public static void main(String[] args) {
        List<String> palavras = Arrays.asList(
                "Java", "Maven", "Streams", "Java", "Gradle", "Java", "Streams", "Programação", "Maven", "Java"
        );

        long total = palavras.stream().count();

        String maisLonga = palavras.stream().max(Comparator.comparingInt(String::length)).orElse("Nenhuma string");

        Map<String, Long> contagens = palavras.stream().collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));

        List<Map.Entry<String, Long>> cincoMaisFrequentes = contagens.entrySet().stream().sorted(Map.Entry.<String, Long>comparingByValue().reversed().thenComparing(Map.Entry.comparingByKey())).limit(5).toList();

        System.out.println("Total de strings: " + total);
        System.out.println("String mais longa: " + maisLonga);
        System.out.println("Cinco strings mais frequentes:");

        cincoMaisFrequentes.forEach(entrada -> System.out.println(entrada.getKey() + " = " + entrada.getValue()));
    }
}