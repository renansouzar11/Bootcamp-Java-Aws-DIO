package Dio;

import java.util.Scanner;

public class Exercicio2 {

	public static void main(String[] args) {
		var scanner = new Scanner(System.in);
		
		System.out.println("DIGITE SUA ALTURA: ");
		var altura = scanner.nextDouble();
		System.out.println("DIGITE SEU PESO: ");
		var peso = scanner.nextDouble();
		
		var imc = (peso/(altura*altura));
		
		System.out.printf("Seu IMC é %.2f, e segundo a tabela, sua avaliação é a seguinte: \n", imc);
		
		if (imc <=18.5) {
			System.out.println("Abaixo do peso");
		}
		else if (imc >=18.6 && imc <=24.9) {
			System.out.println("Peso Ideal");
		}
		else if (imc >=25.0 && imc <=29.9) {
			System.out.println("Levemente acima do peso");
		}
		else if (imc >=30.0 && imc <=34.9) {
			System.out.println("Obesidade Grau I");
		}
		else if (imc >=35.0 && imc <=39.9) {
			System.out.println("Obesidade Grau II (SEVERA)");
		}
		else {
			System.out.println("Obesidade Grau III (MÓRBIDA)");
		}

	}

}
