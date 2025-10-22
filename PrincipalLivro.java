package exercicios_relacoes;

public class PrincipalLivro {

	public static void main(String[] args) {
		
		Autor autor = new Autor("Matt Haig");
		Livro livro = new Livro("A biblioteca da meia-noite", autor);

		System.out.println(livro.getTitulo() + " escrito pelo autor " + livro.getAutor().getNome());
	}
}