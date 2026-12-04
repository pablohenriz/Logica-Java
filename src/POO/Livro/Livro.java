package POO.Livro;

public class Livro {
    // Atributos (caracteristicas do livro)
    // Usamos private para que outras classe nao tenham acesso aos dados dessa classe aqui (por seguranca)
    private String titulo;
    private String autor;
    private int anoPublicacao;


    // Construtor -> serve para criar o objeto apartir da classe
    public Livro(String titulo, String autor, int anoPublicacao ) {
        this.titulo = titulo;
        this.autor = autor;
        this.anoPublicacao = anoPublicacao;
    }

    // Metodo (quando chamado vai fazer essas coisas)
    public void exibirDetalhes() {
        System.out.println("Titulo: "+ titulo);
        System.out.println("Autor: "+ autor);
        System.out.println("Ano: "+ anoPublicacao);
        System.out.println("------------------------");
    }
}
