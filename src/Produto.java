public class Produto {

    //atributos
    private int id;
    private String nome;
    private double preco;
    private int quantidade;

    // Construtor
    public Produto(int id, String nome, double preco, int quantidade) {

        this.id = id;
        this.nome = nome;
        this.preco = preco;
        this.quantidade = quantidade;
    }

    //metodo pra consultar uma informação
    public String getNome() {
        return nome;
    }

    public int getId() {
        return id;
    }

    public double getPreco() {
        return preco;
    }

    public int getQuantidade() {
        return quantidade;
    }

    // Setter: modifica uma informação
    public void setPreco(double novoPreco) {
        if (novoPreco >= 0) {
            this.preco = novoPreco;
        } else {
            System.out.println("Preço negativo é inválido");
        }
    }

    public void setQuantidade(int novaQuantidade) {
        if (novaQuantidade >= 0) {
            this.quantidade = novaQuantidade;
        } else {
            System.out.println("Quantidade negativa é inválida");
        }
    }
}


