package Problema_proposto;

public class Aluno {
	
	public String nome;
	public int idade;
	public double nota1, nota2;
	
	public Aluno(String nome, int idade, double nota1, double nota2) {
		this.nome = nome;
		this.idade = idade;
		this.nota1 = nota1;
		this.nota2 = nota2;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public int getIdade() {
		return idade;
	}

	public void setIdade(int idade) {
		this.idade = idade;
	}

	public double getNota1() {
		return nota1;
	}

	public void setNota1(double nota1) {
		this.nota1 = nota1;
	}

	public double getNota2() {
		return nota2;
	}

	public void setNota2(double nota2) {
		this.nota2 = nota2;
	}
	
	public void exibirInfo() {
		System.out.print("Nome do aluno: " + nome + "\n" +"Idade: " + idade + "\n" + "Nota1: " + nota1 + "\n" + "Nota2: " + nota2 + "\n");
	}
}



