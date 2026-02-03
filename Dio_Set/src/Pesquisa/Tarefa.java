package Pesquisa;

import java.util.Objects;

public class Tarefa {

	private String descricao;
	private boolean conclusao;
	
	public Tarefa(String descricao) {
		this.descricao = descricao;
	}
 
	@Override
	public String toString() {
		return "{" + descricao + ","
				+ conclusao + "}";
	}

	public String getDescricao() {
		return descricao;
	}

	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}

	public boolean isConclusao() {
		return conclusao;
	}

	public void setConclusao(boolean conclusao) {
		this.conclusao = conclusao;
	}

	@Override
	public int hashCode() {
		return Objects.hash(conclusao, descricao);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Tarefa other = (Tarefa) obj;
		return conclusao == other.conclusao && Objects.equals(descricao, other.descricao);
	}
	
	
	
	
}
