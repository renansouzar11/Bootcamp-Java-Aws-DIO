package dio;

public class HalfPrice extends Ticket {

	public HalfPrice(double value, String nameMovie, String audio) {
		super(value, nameMovie, audio);
	}

	@Override
	public double valueFinal() {
		return getValue() / 2;
	}
	
}
