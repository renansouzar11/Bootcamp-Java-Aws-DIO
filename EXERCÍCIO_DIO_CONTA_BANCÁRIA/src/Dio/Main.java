package Dio;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		System.out.println("Digite o valor do depósito inicial: ");
		double inicialDeposit = scanner.nextDouble();
		
		ContaBancaria conta = new ContaBancaria (inicialDeposit);
		int option;
		
		do {
		    System.out.println("============ MENU ============ \n");
		    System.out.println("1 - Consultar saldo");
		    System.out.println("2 - Consultar cheque especial");
		    System.out.println("3 - Depositar dinheiro");
		    System.out.println("4 - Sacar dinheiro");
		    System.out.println("5 - Pagar boleto");
		    System.out.println("6 - Verificar uso do cheque especial");
		    System.out.println("0 - Sair");

		    option = scanner.nextInt();
		    
		    switch(option) {
		    	case 1:
		    		conta.consultBalance();
		    		break;
		    	case 2:
		    		conta.consultCheck();
		    		break;
		    	case 3:
		    		System.out.println("Valor para depósito: ");
		    		double valueDeposit = scanner.nextDouble();
		    		conta.deposit(valueDeposit);
		    		break;
		    	case 4:
		    		System.out.println("Valor para saque: ");
		    		double valueSake = scanner.nextDouble();
		    		conta.drawSomeMoney(valueSake);
		    		break;
		    	case 5:
		    		System.out.println("Valor do boleto: ");
		    		double valueBill = scanner.nextDouble();
		    		conta.payBill(valueBill);
		    		break;
		    	case 6:
		    		conta.verifyUseEspecialCheck();
		    		break;
		    	case 0:
		    		System.out.println("FIM DO PROGRAMA");
		    	default:
		    		System.out.println("OPÇÃO INVÁLIDA");
		    }
		    

	} while (option !=0);
	}
}

