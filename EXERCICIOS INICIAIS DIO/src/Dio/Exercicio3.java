package Dio;

import java.util.Scanner;

public class Exercicio3 {

	public static void main(String[] args) {
		var scanner = new Scanner(System.in);
		
		System.out.println("ESCOLHA UM NÚMERO: ");
		var number = scanner.nextInt();
		
		System.out.printf("Tabuada de %s: \n", number);
		
		for (int i = 1; i<=10; i++) {
			System.out.printf("%s x %s = %s \n", number, i, (number * i));
		}
		

	}

}
