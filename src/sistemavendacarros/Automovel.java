package sistemavendacarros;

/**
 * Interface Automovel
 * Representa um automóvel genérico no sistema de vendas.
 */
public interface Automovel {

    String getMarca();
    String getModelo();
    double getPreco();
    void exibirDetalhes();
}
