package Dio;

import java.util.Scanner;

public class Exercicio4 {

	public static void main(String[] args) {
		var scanner = new Scanner(System.in);
		System.out.println("INFORME UM NÚMERO:");
		var number = scanner.nextInt();
		while (true) {
			System.out.println("INFORME O N° PARA VERIFICAR: ");
			var toVerify = scanner.nextInt();
			if (toVerify < number) {
				System.out.printf("Escolha um número maior do que %s \n", number);
				continue;
			}
			var result = toVerify % number;
			System.out.printf("%s %% %s = %s \n ", toVerify, number, result);
			if (result !=0) break;
		}
		
	}

}
