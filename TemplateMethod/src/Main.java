public class Main {

    public static void main(String[] args) {

        System.out.println("=========== PROCESSAMENTO DE CLIENTES ===========");

        ProcessadorClientes clientes = new ProcessadorClientes();

        clientes.setNome("Isaac Roque");
        clientes.setCpf("123.456.789-00");
        clientes.setGmail("Isaacroquebr@gmail.com");
        clientes.setTelefone("83-99999-9999");

        clientes.processarArquivo();


        System.out.println("\n=========== PROCESSAMENTO DE PRODUTOS ===========");

        ProcessadorProdutos produtos = new ProcessadorProdutos();

        produtos.setCodigo("PDP01");
        produtos.setDescricao("Notebook Gamer");
        produtos.setPreco(4500.00);
        produtos.setQuantidadeEstoque(10);

        produtos.processarArquivo();


        System.out.println("\n=========== PROCESSAMENTO DE VENDAS ===========");

        ProcessadorVendas vendas = new ProcessadorVendas();

        vendas.setDataVenda("11/05/2026");
        vendas.setProdutoVendido("Notebook Gamer");
        vendas.setQuantidade(2);
        vendas.setValorTotal(4500.00);

        vendas.processarArquivo();
    }
}