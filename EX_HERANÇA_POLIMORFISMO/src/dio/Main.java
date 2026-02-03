package dio;

public class Main {

	public static void main(String[] args) {

		Ticket ingresso1 = new Ticket (50,"AZ","Dublado");
		Ticket ingresso2 = new HalfPrice (50,"AZ","Lgendado");
		Ticket ingresso3 = new FamilyTicket (50,"AZ","Legendado",5);
		
		System.out.println("R$ " +ingresso1.valueFinal());
		System.out.println("R$ " +ingresso2.valueFinal());
		System.out.println("R$ " +ingresso3.valueFinal());

	}

}
