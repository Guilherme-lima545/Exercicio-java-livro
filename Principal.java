
public class Principal {
  public static void main(String[] args) {

    Livro[] catalogo = new Livro[5];

    catalogo[0] = new Livro("O Senhor dos Anéis", "J.R.R. Tolkien", 1954);
    catalogo[1] = new Livro("1984", "George Orwell", 1949);
    catalogo[2] = new Livro("Dom Quixote", "Miguel de Cervamtes", 1605);
    catalogo[3] = new Livro("O Pequeno Príncipe", "Antoine de Saint-Exupéry", 1943);
    catalogo[4] = new Livro("A Guerra dos Tronos", "George R.R. Martin", 1996);
  
  System.out.println("Catalogo de Livros:");
  System.out.println("-------------------");

  for (int i = 0; i < catalogo.length; i++) {
    if(catalogo[i].titulo.contains("O")) {
      catalogo[i].exibirinformacoes();
    }
  }
  }
}