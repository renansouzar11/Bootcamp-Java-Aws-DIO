package Dio;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		System.out.println("DIGITE UM TELEFONE: ");
		String entry = scanner.nextLine();
		
		PhoneFormatter
	        .formatar(entry)
	        .ifPresentOrElse(
	                telefone -> System.out.println("Telefone formatado: " + telefone),
	                () -> System.out.println("Entrada inválida")
	        );
			
		
				
	}

}
