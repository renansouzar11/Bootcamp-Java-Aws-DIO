package Dio;

import java.util.Scanner;

public class Exercicio1 {

	public static void main(String[] args) {
		var scanner = new Scanner(System.in);
			
		System.out.println("ESCOLHA UM NÚMERO: ");
		var number1 = scanner.nextInt();
		
		System.out.println("ESCOLHA MAIS UM NÚMERO: ");
		var number2 = scanner.nextInt();
		
		 if (number2 <= number1) { //verificação do segundo n° ser maior que o 1°
	            System.out.println("O segundo número deve ser maior que o primeiro!");
	            return;
	        }
		 
			System.out.println("ESCOLHA UMA OPÇÃO: (1.PAR / 2.ÍMPAR ");
			var choice = scanner.nextInt();
			
			System.out.println("SEQUÊNCIA: ");
			
			for (int i = number2; i>= number1; i--) {
				//começa no 2° e termina no 1° em ordem decrescente
				if (choice == 1 && i%2 == 0) { //ESCOLHA DOS PARES, RESTO IGUAL A ZERO
					System.out.println(i);
				}
				
				if (choice == 2 && i%2 != 0) {//ESCOLHA DOS ÍMPARES, RESTO DIFERENTE DE ZERO
					System.out.println(i);
			}
		
		}
	}
}
