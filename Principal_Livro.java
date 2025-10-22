package projeto_LPA.aula13;

public class Principal_Livro {

	public static void main(String[] args) {
	
		Livro livro = new Livro ("Diario de um banana","Cortela");

		System.out.println("Livo "+livro.getTitulo()+" feito por "+livro.getAutor());
	}

}