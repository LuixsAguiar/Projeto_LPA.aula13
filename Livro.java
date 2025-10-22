package projeto_LPA.aula13;

public class Livro {

	private String titulo;
	private Autor autor;

	public Livro(String titulo, String nomeAutor) {
		this.autor = new Autor(nomeAutor);
		this.titulo = titulo;
	}

	public String getTitulo() {
		return titulo;
	}

	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}

	public String getAutor() {
		return autor.getNome();
	}

}