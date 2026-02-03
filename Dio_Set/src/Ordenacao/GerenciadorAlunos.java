package Ordenacao;

import java.util.HashSet;
import java.util.Set;
import java.util.TreeSet;

public class GerenciadorAlunos {
	private Set<Aluno> listaAlunos;

	public GerenciadorAlunos() {
		this.listaAlunos = new HashSet<>();
	}
	
	public void adicionarAluno(String nome, long matricula, double media) {
		listaAlunos.add(new Aluno(nome, matricula, media));
	}
	
	public void removerAluno(long matricula) {
		Aluno removidos = null;
			if (!listaAlunos.isEmpty()) {
				for (Aluno a : listaAlunos) {
					if (a.getMatricula() == matricula) {
						removidos = a;
						break;
					}
				}
				 listaAlunos.remove(removidos);
			}else {
				System.out.println("LISTA VAZIA");
			}
		}
	
	public void exibirAlunosPorNome(){
		Set <Aluno> porNome = new TreeSet<>(listaAlunos);
		if(!listaAlunos.isEmpty()) {
			System.out.println(porNome);
		}else {
			System.out.println("VAZIO");
		}
	}
	
	public void exibirAlunosPorNota() {
	    Set<Aluno> porNota = new TreeSet<>(new ComparatorNota());

	    if (!listaAlunos.isEmpty()) {
	        porNota.addAll(listaAlunos);
	        System.out.println(porNota);
	    } else {
	        System.out.println("O conjunto está vazio!");
	    }
	}


	 public static void main(String[] args) {
		    // Criando uma instância do GerenciadorAlunos
		    GerenciadorAlunos gerenciadorAlunos = new GerenciadorAlunos();

		    // Adicionando alunos ao gerenciador
		    gerenciadorAlunos.adicionarAluno("João", 123456L, 7.5);
		    gerenciadorAlunos.adicionarAluno("Maria", 123457L, 9.0);
		    gerenciadorAlunos.adicionarAluno("Carlos", 123458L, 5.0);
		    gerenciadorAlunos.adicionarAluno("Ana", 123459L, 6.8);

		    // Exibindo todos os alunos no gerenciador
		    System.out.println("Alunos no gerenciador:");
		    System.out.println(gerenciadorAlunos.listaAlunos);

		    // Removendo um aluno com matrícula inválida e outro pelo número de matrícula
		    gerenciadorAlunos.removerAluno(000L);
		    gerenciadorAlunos.removerAluno(123457L);
		    System.out.println(gerenciadorAlunos.listaAlunos);

		    // Exibindo alunos ordenados por nome
		    gerenciadorAlunos.exibirAlunosPorNome();

		    // Exibindo alunos ordenados por nota
		    gerenciadorAlunos.exibirAlunosPorNota();
		  }
		}
