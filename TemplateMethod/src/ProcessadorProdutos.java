public class ProcessadorProdutos extends ProcessadorArquivo{
    private String codigo;
    private String descricao;
    private double preco;
    private int quantidadeEstoque;

    @Override
    public void validarEstrutura() {
        System.out.println("Validando estrutura do produto");
    }

    @Override
    public void lerDados() {
        System.out.println("Lendo Dados do Produto");
    }

    @Override
    public void processarDados() {
        System.out.println("Processando Dados do Produto:");
        System.out.println("Codigo do Produto: " + codigo);
        System.out.println("Descrição: " + descricao);
        System.out.println("Preço: " + preco);
        System.out.println("Quantidade estoque: " + quantidadeEstoque);
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    public void setQuantidadeEstoque(int quantidadeEstoque) {
        this.quantidadeEstoque = quantidadeEstoque;
    }
}
