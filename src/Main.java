import java.util.Scanner;
import java.util.ArrayList;
public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        //Produto é o tipo da variável, p1 é seu nome, = realiza a atribuição, new cria o objeto e Produto(...) chama seu construtor.
        Produto p1 = new Produto(1, "Mouse Logitech", 89.90, 15);
        Produto p2 = new Produto(2, "Teclado mecânico", 150.00, 10);
        Produto p3 = new Produto(3, "HeadSet Redragon", 200.00, 10);
        Produto p4 = new Produto(4, "WebCam", 300.00, 12);

        Estoque estoque = new Estoque();

        estoque.adicionarProduto(p1);
        estoque.adicionarProduto(p2);
        estoque.adicionarProduto(p3);
        estoque.adicionarProduto(p4);

        System.out.println("Digite o id do novo produto: ");
        int novoId = in.nextInt();
        in.nextLine();

        System.out.println("Digite o nome do novo produto: ");
        String novoNome = in.nextLine();

        System.out.print("Digite o preço do novo produto: ");
        double novoPreco = in.nextDouble();

        System.out.print("Digite a quantidade do novo produto: ");
        int novaQuantidade = in.nextInt();

        Produto novoProduto = new Produto(novoId, novoNome, novoPreco, novaQuantidade);
        estoque.adicionarProduto(novoProduto);


        System.out.println("ID informado: " + novoId);
        System.out.println("Nome do novo produto: " + novoNome);
        System.out.println("Preço: " + novoPreco);
        System.out.println("Quantidade " + novaQuantidade);


        estoque.listarProdutos();

        System.out.print("Digite o id do produto que deseja: ");
        int idBuscado = in.nextInt();

        Produto encontrado = estoque.buscarProdutoporId(idBuscado);
        if (encontrado != null) {
            System.out.println("Produto encontrado: " + encontrado.getNome());
            System.out.println("Preço: " + encontrado.getPreco());
            System.out.println("Quantidade: " + encontrado.getQuantidade());
        } else {
            System.out.println("Produto não encontrado! ");
        }
        ArrayList<Produto> encontrados = estoque.buscarProdutosPorNome("mouse");
        for(int i = 0;i <encontrados.size();i++){
            Produto produto = encontrados.get(i);
            System.out.println((i+1)+ "-"+ produto.getNome());
        }
        System.out.println("Digite o ID do produto que deseja atualizar: ");
        int idParaAtualizar = in.nextInt();

        System.out.println("Digite o novo preço ");
        novoPreco = in.nextDouble();

        estoque.AtualizarPrecoPorId(idParaAtualizar, novoPreco);
        estoque.listarProdutos();
    }

}