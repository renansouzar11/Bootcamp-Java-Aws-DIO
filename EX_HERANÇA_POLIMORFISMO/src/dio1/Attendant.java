package dio1;

public class Attendant extends User{
	
	private double cashValue;
	
	public Attendant(String name, String email, String password) {
		super(name, email, password, false);
		this.cashValue = 0.0;
	}

	 public double getCashValue() {
	        return cashValue;
	    }

	public void recebimentPay(double value) {
		if (value > 0) {
			cashValue += value;
			System.out.println("Pagamento recebido. Caixa atual: R$ " + cashValue);
		}
	}
	
	public void closeCash() {
        System.out.println("Caixa fechado. Total: R$ " + cashValue);
        cashValue = 0;
    }
}
