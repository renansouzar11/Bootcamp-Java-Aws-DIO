package dio;

public class FamilyTicket extends Ticket {

	private int persons;
	
	public FamilyTicket(double value, String nameMovie, String audio, int persons) {
		super(value, nameMovie, audio);
		this.persons = persons;
	}

	public int getPersons() {
		return persons;
	}

	public void setPersons(int persons) {
		this.persons = persons;
	}

	@Override
	public double valueFinal() {
		double total = getValue() * persons;
		if (persons > 3) {
			total *= 0.95;
		}
		return total;
	}

}
