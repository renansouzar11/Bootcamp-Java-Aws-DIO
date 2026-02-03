package Dio;

public class ContaBancaria { 
	
	double balance;
	double limitCheck;
	double checkUsed;
	
	public ContaBancaria(double inicialDeposit) {
	    this.balance = inicialDeposit;
	    if (inicialDeposit <= 500) {
	        this.limitCheck = 50;
	    } else {
	        this.limitCheck = inicialDeposit * 0.5;
	    }

	    this.checkUsed = 0;
	   
	}
	public void consultBalance() {
	    System.out.println("Saldo atual: R$ " + balance);
	}
	public void consultCheck() {
		System.out.println("Limite do cheque especial: R$ " + limitCheck);
		System.out.println("Cheque especial usado: R$ " + checkUsed);
		System.out.println("Cheque especial disponível: R$ " + (limitCheck - checkUsed));
	}
	
	public void verifyUseEspecialCheck() {
		if (checkUsed > 0) {
			System.out.println("A conta está usando cheque especial no valor de R$ " + checkUsed);
		} else {
			System.out.println("A conta não está usando cheque especial");
		}
	}
	
	public void deposit(double value) {
		balance += value;
		System.out.printf("Depósito de R$%s realizado com sucesso \n", value);
		
		if (checkUsed > 0) {
			double taxa = checkUsed * 0.2;
			
			if (balance >= taxa) {
				balance -= taxa;
				System.out.println("Taxa de cheque especial cobrada: R$ " + taxa);
			} else {
				System.out.println("Saldo insuficiente para realizar a cobrança da taxa do cheque especial");
			}
		}
	}
	public void drawSomeMoney(double value) {
		double totalLimit = balance + (limitCheck - checkUsed);
		
		if (value > totalLimit) {
			System.out.println("Saldo isuficiente");
			return;
		}
		balance -= value;
		
		if (balance <= 0) {
			checkUsed = Math.abs(balance);
		}
		System.out.println("Saque realizado de R$ " + value);
	}
	
	public void payBill(double value) {
	    if (value > (balance + limitCheck)) {
	    	System.out.println("Não há saldo para realizar a operação");
	    	return;
	    } else {
	    	System.out.println("Boleto pago no valor de R$ " + value);
	    }
	}

}
