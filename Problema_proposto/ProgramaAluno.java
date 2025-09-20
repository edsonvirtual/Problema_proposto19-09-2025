package Problema_proposto;

public class ProgramaAluno {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Aluno aluno1 = new Aluno ("Edson", 40, 9.5, 9.9);
		Aluno aluno2 = new Aluno ("Leticia", 6, 8.5, 10);
		
		System.out.println("---------ALUNO 1-----------");
		aluno1.exibirInfo();
		System.out.println("---------ALUNO 2-----------");
		aluno2.exibirInfo();
		
		
	}

}
