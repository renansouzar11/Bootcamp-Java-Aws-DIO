package dio1;

public class Main {

	public static void main(String[] args) {
	
		User u1 = new Manaer("Ana", "ana@email.com", "123");
		User u2 = new Salesman("João", "joao@email.com", "123");
		User u3 = new Attendant("Maria", "maria@email.com", "123");

		u1.logIn("123");
		u2.logIn("123");
		u3.logIn("123");
		 
		Attendant atendente = new Attendant(
			    "Carlos",
			    "carlos@empresa.com",
			    "99999"
			);
		atendente.recebimentPay(150.00);
		atendente.recebimentPay(200.00);
		
		System.out.println("Caixa atual: R$ " + atendente.getCashValue());
		
		atendente.closeCash();
		System.out.println(atendente.getCashValue()); // 0.0


	}

}
