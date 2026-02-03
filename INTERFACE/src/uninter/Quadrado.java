package uninter;

public class Quadrado implements Imprimivel{
	int medidaLado;

	public Quadrado(int medidaLado) {
		super();
		this.medidaLado = medidaLado;
	}

	@Override
	public void imprimir() {
		System.out.println("Quadrado");
		System.out.println("Medida Lado: "+ medidaLado);
		System.out.println("Area: "+ (4*medidaLado));
		System.out.println("---------------");
		
	}

	
}
