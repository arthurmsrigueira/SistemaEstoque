import java.util.ArrayList;

public class Estoque {

    private ArrayList<Produto> produtos;

    public Estoque() {
        produtos = new ArrayList<>();
    }

    public void adicionarProduto(Produto produto) {
        Produto existente = buscarProdutoporId(produto.getId());
        if (existente == null) {
            produtos.add(produto);
        } else {
            System.out.println("ID JÁ EXISTENTE ");
        }
    }

    public void listarProdutos() {
        for (Produto produto : produtos) {
            System.out.println("ID: " + produto.getId());
            System.out.println("Nome: " + produto.getNome());
            System.out.println("Preço: " + produto.getPreco());
            System.out.println("Quantidade: " + produto.getQuantidade());
            System.out.println("---------------------");

        }
    }

    public Produto buscarProdutoporId(int id) {
        for (Produto produto : produtos) {
            if (produto.getId() == id) {
                return produto;
            }
        }
        return null;
    }

    public void removerProdutoPorId(int id) {
        Produto produtoEncontrado = buscarProdutoporId(id);
        if (produtoEncontrado != null) {
            produtos.remove(produtoEncontrado);
            System.out.println("Sucesso ");
        } else {
            System.out.println("Produto não encontrado ");
        }
    }

    public void AtualizarPrecoPorId(int id, double novoPreco) {
        Produto produtoEncontrado = buscarProdutoporId(id);
        if (produtoEncontrado != null) {
            produtoEncontrado.setPreco(novoPreco);
        } else {
            System.out.println("Produto não encontrado");
        }

    }

    public ArrayList<Produto> buscarProdutosPorNome(String termo) {
        ArrayList<Produto> resultados = new ArrayList<>();
        for (Produto produto : produtos) {
            if (produto.getNome().toLowerCase().contains(termo.toLowerCase())) {
                resultados.add(produto);
            }
        }
        return resultados;
    }
}


