package UNINTER;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class Reveverso {

	public static void main(String[] args) {
		ArrayList<Integer> megasena = new ArrayList<Integer>();
		
		Scanner teclado = new Scanner(System.in);
		
		ArrayList<String> listaNomes = new ArrayList<String>();
		System.out.println("DIGITE A QNT DE NOMES");
		int qtd = teclado.nextInt();
		String nome;
		for (int i=0; i<qtd; i++) {
			nome = teclado.next();
			listaNomes.add(nome);
		}
		
		
		/*for(int i=listaNomes.size()-1; i>=0; i--) {
			System.out.println(listaNomes.get(i));
		}*/
		System.out.println("ORDEM NORMAL");
		System.out.println(listaNomes);
		
		Collections.reverse(listaNomes);
		System.out.println("ORDEM REVERSA:");
		System.out.println(listaNomes);
		
	}
}