public abstract class ProcessadorArquivo {

    public void abrirArquivo() {
        System.out.println("Abrindo arquivo");
    }

    public void salvarResultado() {
        System.out.println("Salvando resultado");
    }

    public void fecharArquivo() {
        System.out.println("Fechando arquivo");
    }

    public abstract void validarEstrutura();

    public abstract void lerDados();

    public abstract void processarDados();

    public final void processarArquivo(){
        abrirArquivo();
        validarEstrutura();
        lerDados();
        processarDados();
        salvarResultado();
        fecharArquivo();
    }



}
