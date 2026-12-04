package POO.Livro;

public class Main {
    public static void main(String[] args) {

        //Criando o livro chamando pelo tipo dele e criando com base nas informacoes dele
        Livro meuLivro = new Livro("EXO", "FONDA LEE", 2010);

        //Chamando o metodo criado antes para poder aparecer as informacoes quando rodar o codigo
        meuLivro.exibirDetalhes();
    }
}
