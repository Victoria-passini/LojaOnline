public class SistemaDaLoja {

    // aqui os atributos estão protegidos, somente as classes filhas
    //terão acesso a elas

    protected String nomeDoProduto;
    protected int precoDoProduto;


    //construtor mae

    public SistemaDaLoja(String nomeDoProduto, int precoDoProduto) {
        this.nomeDoProduto = nomeDoProduto;
        this.precoDoProduto = precoDoProduto;
    }

    //metodo para ler os dados em outras partes do sistema

    public String getNomeDoProduto() {
        return nomeDoProduto;

    }

    public double getPrecoDoProduto() {
        return precoDoProduto;
    }
}

