public class Main {
    public static void main(String[] args) {
        Livro livro1 = new Livro("O Senhor dos Anéis", "J.R.R. Tolkien", 1954, 59.90, true);
        Livro livro2 = new Livro("Harry Potter e a Pedra Filosofal", "J.K. Rowling", 1997, 39.90, true);
        Livro livro3 = new Livro("O Hobbit", "J.R.R. Tolkien", 1937, 49.90, true);

        Biblioteca biblioteca = new Biblioteca(10);
        biblioteca.adicionarLivro(livro1);
        biblioteca.adicionarLivro(livro2);
        biblioteca.adicionarLivro(livro3);

        System.out.println("Livros disponíveis:");
        biblioteca.listarLivrosDisponiveis();

        System.out.println("\nEmprestando 'O Senhor dos Aneis'...");
        livro1.emprestar();

        System.out.println("\nLivros disponiveis apos emprestimo:");
        biblioteca.listarLivrosDisponiveis();

        System.out.println("\nValor total dos livros na biblioteca: R$ " + biblioteca.calcularValorTotal());
    }
}
