package dio;

public class Ticket {
	
	private double value;
	private String nameMovie;
	private String audio;
	
	public Ticket(double value,String nameMovie, String audio) {
		this.value = value;
		this.nameMovie = nameMovie;
		this.audio = audio;
	}
	
	public double getValue() {
		return value;
	}
	public void setValue(int value) {
		this.value = value;
	}
	public String getNameMovie() {
		return nameMovie;
	}
	public void setNameMovie(String nameMovie) {
		this.nameMovie = nameMovie;
	}
	public String getAudio() {
		return audio;
	}
	public void setAudio(String audio) {
		this.audio = audio;
	}	
	
	public double valueFinal() {
		return value;
	}
}
