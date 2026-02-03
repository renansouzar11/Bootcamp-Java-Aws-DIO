package pesquisa;

import java.util.HashMap;
import java.util.Map;

public class ContagemPalavras {
	private Map <String, Integer> listaPalavras;

	public ContagemPalavras() {
		this.listaPalavras = new HashMap<>();
	}
	
	public void adicionarPalavra (String palavra, Integer contagem) {
		listaPalavras.put(palavra, contagem);
	}
	
	public void removedorPalavra (String palavra) {
		if (!listaPalavras.isEmpty()) {
			listaPalavras.remove(palavra);
		}else {
			System.out.println("Lista vazia");
		}
	}
	
	public int exibirContagemPalavras() {
		 int contagemTotal = 0;
		    for (int contagem : listaPalavras.values()) {
		      contagemTotal += contagem;
		    }
		    return contagemTotal;
		  }

	public String encontrarPalavraMaisFrequente() {
		String PalavraMaisFrequente = null;
	    int maiorContagem = 0;
	    for(Map.Entry<String, Integer> entry : listaPalavras.entrySet()) {
	    	 if (entry.getValue() > maiorContagem) {  
	    	        maiorContagem = entry.getValue();
	    	        PalavraMaisFrequente = entry.getKey();
	    	      }
	    	    }
	    	    return PalavraMaisFrequente;
	    	  }

public static void main(String[] args) {
	ContagemPalavras contagemLinguagens = new ContagemPalavras();

    // Adiciona linguagens e suas contagens
    contagemLinguagens.adicionarPalavra("Java", 2);
    contagemLinguagens.adicionarPalavra("Python", 8);
    contagemLinguagens.adicionarPalavra("JavaScript", 1);
    contagemLinguagens.adicionarPalavra("C#", 6);

    // Exibe a contagem total de linguagens
    System.out.println("Existem " + contagemLinguagens.exibirContagemPalavras() + " palavras.");

    // Encontra e exibe a linguagem mais frequente
    String linguagemMaisFrequente = contagemLinguagens.encontrarPalavraMaisFrequente();
    System.out.println("A linguagem mais frequente é: " + linguagemMaisFrequente);
  }
}

	
