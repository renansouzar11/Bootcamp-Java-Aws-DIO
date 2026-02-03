package Ordenação;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class OrdenacaoNumeros{
	
	private List <Integer> numeros;

	public OrdenacaoNumeros() {
		this.numeros = new ArrayList<>();
	}
	
	public void adicionarNumero(int numero) {
		this.numeros.add(numero);
	}
	
	public List<Integer> ordenarAscendente() {
		List<Integer> numerosAscendentes = new ArrayList<>(this.numeros);
		if (!numeros.isEmpty()) {
			Collections.sort(numerosAscendentes);
			return numerosAscendentes;
		} else {
			throw new RuntimeException("LISTA VAZIA");
		}
	}
	
	public List<Integer> ordenarDescendente() {
	    List<Integer> numerosAscendente = new ArrayList<>(this.numeros);
	    if (!numeros.isEmpty()) {
	      numerosAscendente.sort(Collections.reverseOrder());
	      return numerosAscendente;
	    } else {
	      throw new RuntimeException("A lista está vazia!");
	    }
	  }
		
	public void exibir() {
		System.out.println(this.numeros);
	}
	
public static void main(String[] args) {
    // Criando uma instância da classe OrdenacaoNumeros
    OrdenacaoNumeros numeros = new OrdenacaoNumeros();

    // Adicionando números à lista
    numeros.adicionarNumero(2);
    numeros.adicionarNumero(5);
    numeros.adicionarNumero(4);
    numeros.adicionarNumero(1);
    numeros.adicionarNumero(99);

    // Exibindo a lista de números adicionados
    numeros.exibir();

    // Ordenando e exibindo em ordem ascendente
    System.out.println(numeros.ordenarAscendente());

    // Exibindo a lista
    numeros.exibir();

    // Ordenando e exibindo em ordem descendente
    System.out.println(numeros.ordenarDescendente());

    // Exibindo a lista
    numeros.exibir();
  }
}
