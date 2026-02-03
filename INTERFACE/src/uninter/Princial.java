package uninter;

import java.util.ArrayList;

public class Princial {

	public static void main(String[] args) {

		Funcionario f = new Funcionario("Mario", "111.222.333.4");
		Carro c = new Carro("Palio", "Cinza", 4);
		Quadrado q = new Quadrado(10);
		
		ArrayList<Imprimivel> lista = new ArrayList ();
		
		lista.add(q);
		lista.add(c);
		lista.add(f);
		
		Imprimivel i = f;
		i.imprimir();
		i=c;
		i.imprimir();
		i=q;
		i.imprimir();
	}

}
