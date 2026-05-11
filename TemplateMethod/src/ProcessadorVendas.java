public class ProcessadorVendas extends ProcessadorArquivo{

    private String dataVenda;
    private String produtoVendido;
    private double quantidade;
    private double valorTotal;

    @Override
    public void validarEstrutura() {
        System.out.println("Validando estrutura da Venda");
    }

    @Override
    public void lerDados() {
        System.out.println("Lendo Dados da Venda");
    }

    @Override
    public void processarDados() {
        System.out.println("Processando Dados da venda:");
        System.out.println("Data da venda: " + dataVenda);
        System.out.println("Produto: " + produtoVendido);
        System.out.println("Quantidade: " + quantidade);
        System.out.println("Valor total: " + valorTotal);

    }

    public void setDataVenda(String dataVenda) {
        this.dataVenda = dataVenda;
    }

    public void setProdutoVendido(String produtoVendido) {
        this.produtoVendido = produtoVendido;
    }

    public void setQuantidade(double quantidade) {
        this.quantidade = quantidade;
    }

    public void setValorTotal(double valorTotal) {
        this.valorTotal = valorTotal;
    }
}
