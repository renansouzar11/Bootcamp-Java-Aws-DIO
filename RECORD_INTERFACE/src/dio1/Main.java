package dio1;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
	
		Scanner scanner = new Scanner(System.in);
		int option;
		
		do {
            System.out.println("\n=== CALCULO DE IMPOSTOS ===");
            System.out.println("1 - Alimentação");
            System.out.println("2 - Saúde e Bem-estar");
            System.out.println("3 - Vestuário");
            System.out.println("4 - Cultura");
            System.out.println("0 - Sair");
            System.out.print("Escolha o tipo do produto: ");

            // usamos nextLine para evitar bugs de buffer
            option = Integer.parseInt(scanner.nextLine());
            
            
            if (option == 0) {
            	System.out.println("ENCERRANDO");
            	break;
            }

            System.out.print("Nome do produto: ");
            String name = scanner.nextLine();
            System.out.print("Valor do produto: ");
            double value =scanner.nextDouble();
            scanner.nextLine();
            
         // record Produto
            Product produto = new Product(name, value);
            
         // interface funcional
            CalculatorTax calculadora;

            switch (option) {
                case 1 -> calculadora = p -> p.value() * 0.01;
                case 2 -> calculadora = p -> p.value() * 0.015;
                case 3 -> calculadora = p -> p.value() * 0.025;
                case 4 -> calculadora = p -> p.value() * 0.04;
                default -> {
                    System.out.println("Opção inválida!");
                    calculadora = null;
                }
            }
             
           double tax = calculadora.calculator(produto);
           
           System.out.println("Produto: " + produto.nome());
           System.out.println("Imposto: R$ " + tax);
           
		} while (true);

    }
}
