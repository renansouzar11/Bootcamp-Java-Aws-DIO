package operações_Basicas;

import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

public class ConjuntoPalavrasUnicas {
	  private Set<String> palavras;

	  public ConjuntoPalavrasUnicas() {
	    this.palavras = new HashSet<>();
	  }
	  
	  @Override
	public int hashCode() {
		return Objects.hash(palavras);
	}

	  @Override
	  public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		ConjuntoPalavrasUnicas other = (ConjuntoPalavrasUnicas) obj;
		return Objects.equals(palavras, other.palavras);
	  }

	  public void adicionarPalavra(String palavra) {
		  palavras.add(palavra);
	  }
	  
	  public void removerPalavra(String palavra) {
		  if (palavras.contains(palavra)) {
		  	palavras.remove(palavra);
	  	  }else {
	  		  System.out.println("Não há essa palavra no Set");
	  	  }
	  }
	  
	  public boolean verificarPalavra(String palavra) {
		  return palavras.contains(palavra);
	  }
	  
	  public void exibirPalavrasUnicas() {
		  System.out.println(palavras);
	  }
	  
	  public static void main(String[] args) {
		    // Criando uma instância da classe ConjuntoPalavrasUnicas
		    ConjuntoPalavrasUnicas conjuntoLinguagens = new ConjuntoPalavrasUnicas();

		    // Adicionando linguagens únicas ao conjunto
		    conjuntoLinguagens.adicionarPalavra("Java");
		    conjuntoLinguagens.adicionarPalavra("Python");
		    conjuntoLinguagens.adicionarPalavra("JavaScript");
		    conjuntoLinguagens.adicionarPalavra("Python");
		    conjuntoLinguagens.adicionarPalavra("C++");
		    conjuntoLinguagens.adicionarPalavra("Ruby");

		    // Exibindo as linguagens únicas no conjunto
		    conjuntoLinguagens.exibirPalavrasUnicas();

		    // Removendo uma linguagem do conjunto
		    conjuntoLinguagens.removerPalavra("Python");
		    conjuntoLinguagens.exibirPalavrasUnicas();

		    // Removendo uma linguagem inexistente
		    conjuntoLinguagens.removerPalavra("Swift");

		    // Verificando se uma linguagem está no conjunto
		    System.out.println("A linguagem 'Java' está no conjunto? " + conjuntoLinguagens.verificarPalavra("Java"));
		    System.out.println("A linguagem 'Python' está no conjunto? " + conjuntoLinguagens.verificarPalavra("Python"));

		    // Exibindo as linguagens únicas atualizadas no conjunto
		    conjuntoLinguagens.exibirPalavrasUnicas();
		  }
}
