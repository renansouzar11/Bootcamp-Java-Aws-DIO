package Ordenacao;

import java.util.Comparator;
import java.util.Objects;

public class Aluno implements Comparable<Aluno> {

	private String nome;
	private long matricula;
	private double nota;
	
	public Aluno(String nome, long matricula, double nota) {
		super();
		this.nome = nome;
		this.matricula = matricula;
		this.nota = nota;
	}

	@Override
	  public boolean equals(Object o) {
	    if (this == o) return true;
	    if (!(o instanceof Aluno aluno)) return false;
	    return Objects.equals(getMatricula(), aluno.getMatricula());
	  }
	
	  @Override
	  public int hashCode() {
	    return Objects.hash(getMatricula());
	  }

	
	@Override
	public int compareTo(Aluno aluno) {
		return nome.compareTo(aluno.getNome());
	}
	
	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public long getMatricula() {
		return matricula;
	}

	public void setMatricula(long matricula) {
		this.matricula = matricula;
	}

	public double getNota() {
		return nota;
	}

	public void setNota(double nota) {
		this.nota = nota;
	}

	@Override
	public String toString() {
		return "Aluno [nome=" + nome + ", matricula=" + matricula + ", nota=" + nota + "]";
	}
	
public class ComparatorNota implements Comparator<Aluno> {
	  @Override
	   public int compare(Aluno a1, Aluno a2) {
	       return Double.compare(a1.getNota(), a2.getNota());
	    }
	}
}
