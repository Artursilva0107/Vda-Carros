package sistemavendacarros;

/**
 * Classe Venda
 * Representa uma transação de venda de um automóvel a um cliente.
 */
public class Venda {

    private Cliente cliente;
    private Automovel automovel;
    private int qtde;
    private double pgo; // valor pago / pagamento

    public Venda(Cliente cliente, Automovel automovel, int qtde) {
        this.cliente = cliente;
        this.automovel = automovel;
        this.qtde = qtde;
        this.pgo = automovel.getPreco() * qtde;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public Automovel getAutomovel() {
        return automovel;
    }

    public void setAutomovel(Automovel automovel) {
        this.automovel = automovel;
        this.pgo = automovel.getPreco() * qtde;
    }

    public int getQtde() {
        return qtde;
    }

    public void setQtde(int qtde) {
        this.qtde = qtde;
        this.pgo = automovel.getPreco() * qtde;
    }

    public double getPgo() {
        return pgo;
    }

    public void setPgo(double pgo) {
        this.pgo = pgo;
    }

    public void realizarVenda() {
        System.out.println("========================================");
        System.out.println("          REALIZANDO VENDA              ");
        System.out.println("========================================");
        System.out.println("Cliente   : " + cliente.getNome());
        System.out.println("Veículo   : " + automovel.getMarca() + " " + automovel.getModelo());
        System.out.println("Quantidade: " + qtde);
        System.out.printf("Total Pago: R$ %.2f%n", pgo);
        System.out.println("========================================");
        System.out.println("Venda realizada com sucesso!");
    }

    public void exibirDetalhes() {
        realizarVenda();
    }
}
