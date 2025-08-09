import java.util.ArrayList;

public class Biblioteca {
    private Livro[] livros;
    private int quantidadeLivros;

    public Biblioteca(int capacidade) {
        livros = new Livro[capacidade];
        quantidadeLivros = 0;
    }

    public void adicionarLivro(Livro livro) {
        if (quantidadeLivros < livros.length) {
            livros[quantidadeLivros++] = livro;
        } else {
            System.out.println("Capacidade máxima da biblioteca atingida.");
        }
    }

    public Livro buscarLivroPorTitulo(String titulo) {
        for (int i = 0; i < quantidadeLivros; i++) {
            if (livros[i].getTitulo().equalsIgnoreCase(titulo)) {
                return livros[i];
            }
        }
        return null;
    }

    public void listarLivrosDisponiveis() {
        for (int i = 0; i < quantidadeLivros; i++) {
            if (livros[i].isDisponivel()) {
                System.out.println(livros[i].getTitulo() + " - " + livros[i].getAutor());
            }
        }
    }

    public double calcularValorTotal() {
        double total = 0;
        for (int i = 0; i < quantidadeLivros; i++) {
            total += livros[i].getPreco();
        }
        return total;
    }
}
