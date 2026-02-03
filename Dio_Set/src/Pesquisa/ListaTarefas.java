package Pesquisa;

import java.util.HashSet;
import java.util.Set;

public class ListaTarefas {
	
	Set <Tarefa> tarefas;

	public ListaTarefas() {
		this.tarefas = new HashSet<>();
	}
	
	public void adicionarTarefa(String descricao) {
		tarefas.add(new Tarefa(descricao));
	}
	
	public void removerTarefa(String descricao) {
		Tarefa tarefasRemover = null;
		if (!tarefas.isEmpty()) {
			for (Tarefa t : tarefas) {
				if (t.getDescricao().equalsIgnoreCase(descricao)) {
					tarefasRemover = t;
					break;
				}
		      }
		      tarefas.remove(tarefasRemover);
		    } else {
		      System.out.println("O conjunto está vazio");
		    }

		    if(tarefasRemover == null) {
		      System.out.println("Tarefa não encontrada!");
		    }
		  }
	
	public void exibirTarefas() {
		System.out.println(tarefas);
	}
	
	public int contarTarefas() {
		return tarefas.size();
	}
	
	public Set<Tarefa> obterTarefasConcluidas(){
		Set <Tarefa> concluidas = new HashSet<>();
		for (Tarefa t : tarefas) {
			if(t.isConclusao());{
			concluidas.add(t);
			}
		}
		return concluidas;
	}
	
	public Set <Tarefa> obterTarefasPendenetes(){
		Set <Tarefa> pendentes = new HashSet<>();
		for (Tarefa t : tarefas) {
			if(!t.isConclusao());{
			pendentes.add(t);
			}
		}
		return pendentes;
	}
		
	public void marcarTarefaConcluida(String descricao) {
		for (Tarefa t: tarefas) {
			if (t.getDescricao().equalsIgnoreCase(descricao)) {
				t.setConclusao(true);
			}
		}
	}
	
	public void marcarTarefaPendente(String descricao) {
		Tarefa pendentes = null;
		for (Tarefa t : tarefas) {
			if (t.getDescricao().equalsIgnoreCase(descricao)) {
				pendentes = t;
				break;
			}
		}
		if (pendentes != null) {
			if (pendentes.isConclusao()) {
				pendentes.setConclusao(false);
			}
		}else {
			System.out.println("NÃO ENCONTREI A TAREFA");
		}
	}
		
	public void limparListaTarefas() {
		if (!tarefas.isEmpty()) {
			tarefas.clear();
		}else {
			System.out.println("A LISTA ESTÁ VAZIA");
		}
	}
	
	public static void main(String[] args) {
	    // Criando uma instância da classe ListaTarefas
	    ListaTarefas listaTarefas = new ListaTarefas();

	    // Adicionando tarefas à lista
	    listaTarefas.adicionarTarefa("Estudar Java");
	    listaTarefas.adicionarTarefa("Fazer exercícios físicos");
	    listaTarefas.adicionarTarefa("Organizar a mesa de trabalho");
	    listaTarefas.adicionarTarefa("Ler livro");
	    listaTarefas.adicionarTarefa("Preparar apresentação");

	    // Exibindo as tarefas na lista
	    listaTarefas.exibirTarefas();

	    // Removendo uma tarefa
	    listaTarefas.removerTarefa("Fazer exercícios físicos");
	    listaTarefas.exibirTarefas();

	    // Contando o número de tarefas na lista
	    System.out.println("Total de tarefas na lista: " + listaTarefas.contarTarefas());

	    // Obtendo tarefas pendentes
	    System.out.println(listaTarefas.obterTarefasPendenetes());

	    // Marcando tarefas como concluídas
	    listaTarefas.marcarTarefaConcluida("Ler livro");
	    listaTarefas.marcarTarefaConcluida("Estudar Java");

	    // Obtendo tarefas concluídas
	    System.out.println(listaTarefas.obterTarefasConcluidas());

	    // Marcando tarefas como pendentes
	    listaTarefas.marcarTarefaPendente("Estudar Java");
	    listaTarefas.exibirTarefas();

	    // Limpando a lista de tarefas
	    listaTarefas.limparListaTarefas();
	    listaTarefas.exibirTarefas();
	  }
	}

