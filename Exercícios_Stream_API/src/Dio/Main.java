package Dio;

import java.text.NumberFormat;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.OptionalDouble;
import java.util.stream.Collectors;

public class Main {

	public static void main(String[] args) {
		
		List<Integer> numeros = Arrays.asList(
                1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 5, 4, 3
        );
		
		// Desafio 1 - Mostre a lista na ordem numérica:
		System.out.println("Desafio 1 - Mostre a lista na ordem numérica:");
		numeros.stream()
    			.sorted()
    			.forEach(System.out::println);
		System.out.println("-------------");
	
	//Desafio 2 - Imprima a soma dos números pares da lista:
		int somaPar = numeros.stream()
				.filter(n -> n % 2 == 0)
				.mapToInt(Integer::intValue)
				.sum();
		System.out.println("Desafio 2 - Imprima a soma dos números pares da lista:");
		System.out.println(somaPar);
		System.out.println("-------------");

	//Desafio 3 - Verifique se todos os números da lista são positivos:
		boolean todosPositivos = numeros.stream()
                .allMatch(n -> n > 0);
		System.out.println("Desafio 3 - todos os números da lista são positivos? ");
        System.out.println(todosPositivos);
        System.out.println("-------------");

    //Desafio 4 - Remova todos os valores ímpares:
        List<Integer> apenasPares = numeros.stream()
                .filter(n -> n % 2 == 0)
                .collect(Collectors.toList());
        System.out.println("Desafio 4 - Removendo todos os valores ímpares:");
        System.out.println(apenasPares);
        System.out.println("-------------");
	
	
    // Desafio 5 - Calcule a média dos números maiores que 5:
        OptionalDouble media = numeros.stream()
                .filter(n -> n > 5)
                .mapToInt(Integer::intValue)
                .average();
        System.out.println("Desafio 5 - Média dos números maiores que 5:");
        if (media.isPresent()) {
            System.out.println(media.getAsDouble());
        } else {
            System.out.println("Não há números maiores que 5:");
        }
        System.out.println("-------------");
        
    //Desafio 6 - Verificar se a lista contém algum número maior que 10:
        boolean maiorQueDez = numeros.stream()
                .anyMatch(n -> n > 10);
        System.out.println("Desafio 6 - A lista contém algum número maior que 10? ");
        System.out.println(maiorQueDez);
        System.out.println("-------------");
        
    //Desafio 7 - Encontrar o segundo número maior da lista:
        Optional<Integer> segundoMaior = numeros.stream()
                .distinct()
                .sorted((a, b) -> b - a)
                .skip(1)
                .findFirst();
        System.out.println("Desafio 7 - O segundo número maior da lista é:");
        segundoMaior.ifPresent(System.out::println);
        System.out.println("-------------");
        
     //Desafio 8 - Somar os dígitos de todos os números da lista:

        int somaDigitos = numeros.stream()
                .flatMapToInt(n -> String.valueOf(n).chars()
                        .map(c -> c - '0'))
                .sum();
        System.out.println("Desafio 8 - Dígitos de todos os números da lista:");
        System.out.println(somaDigitos);
        System.out.println("-------------");

     //Desafio 9 - Verificar se todos os números da lista são distintos (não se repetem):
        boolean distintos = numeros.stream()
                .distinct()
                .count() == numeros.size();
        System.out.println("Desafio 9 - Todos os números da lista são distintos?");
        System.out.println(distintos);
        System.out.println("-------------");
        
     //Desafio 10 - Agrupe os valores ímpares múltiplos de 3 ou de 5:
        Map<String, List<Integer>> agrupados = numeros.stream()
                .filter(n -> n % 2 != 0)
                .filter(n -> n % 3 == 0 || n % 5 == 0)
                .collect(Collectors.groupingBy(
                        n -> n % 3 == 0 ? "Múltiplos de 3" : "Múltiplos de 5"
                ));
        System.out.println("Desafio 10 - Agrupamento dos valores ímpares múltiplos de 3 ou de 5:");
        System.out.println(agrupados);
        System.out.println("-------------");

     //Desafio 11 - Encontre a soma dos quadrados de todos os números da lista:
        int somaDosQuadrados = numeros.stream()
                .mapToInt(n -> n * n)
                .sum();
        System.out.println("Desafio 11 - Soma dos quadrados de todos os números:");
        System.out.println(somaDosQuadrados);
        System.out.println("-------------");
        
     //Desafio 12 - Encontre o produto de todos os números da lista:
        		int produto = numeros.stream()
                .reduce(1, (a, b) -> a * b);
        NumberFormat formatador = NumberFormat.getInstance(new Locale("pt", "BR"));

        System.out.println("Desafio 12 - Produto de todos os números:");
        System.out.println(formatador.format(produto));
        System.out.println("-------------");
        
     //Desafio 13 - Filtrar os números que estão dentro de um intervalo:
        List<Integer> intervalo = numeros.stream()
                .filter(n -> n >= 5 && n <= 10)
                .collect(Collectors.toList());
        System.out.println("Desafio 13 - números que estão dentro de 5 e 10:");
        System.out.println(intervalo);
        System.out.println("-------------");

        
     //Desafio 14 - Encontre o maior número primo da lista:
        System.out.println("Desafio 14 - Encontre o maior número primo da lista");
        Optional<Integer> maiorPrimo = numeros.stream()
                .filter(Main::ehPrimo)
                .max(Integer::compareTo);
        maiorPrimo.ifPresent(System.out::println);
        }

        private static boolean ehPrimo(int n) {
            if (n < 2) return false;
            for (int i = 2; i <= Math.sqrt(n); i++) {
                if (n % i == 0) {
                    return false;
                }
            }
            return true;
        }
    }