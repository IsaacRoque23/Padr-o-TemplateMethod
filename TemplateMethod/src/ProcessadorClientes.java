public class ProcessadorClientes extends ProcessadorArquivo{

    private String nome;
    private String cpf;
    private String gmail;
    private String telefone;

    @Override
    public void validarEstrutura() {
        System.out.println("Validando estrutura de clientes");
    }

    @Override
    public void lerDados() {
        System.out.println("lendo Dados dos clientes");
    }

    @Override
    public void processarDados() {
        System.out.println("Processando dados do cliente: ");
        System.out.println("Nome : " + nome);
        System.out.println("CPF : " + cpf);
        System.out.println("Gmail : " + gmail);
        System.out.println("Telefone : " + telefone);
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public void setGmail(String gmail) {
        this.gmail = gmail;
    }

    public void setTelefone(String telefone) {
        telefone = telefone;
    }
}
