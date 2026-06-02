package sistemavendacarros;

/**
 * Classe Carro
 * Implementa a interface Automovel.
 */
public class Carro implements Automovel {

    private String marca;
    private String modelo;
    private double preco;
    private int anoFabricacao;

    public Carro(String marca, String modelo, double preco, int anoFabricacao) {
        this.marca = marca;
        this.modelo = modelo;
        this.preco = preco;
        this.anoFabricacao = anoFabricacao;
    }

    @Override
    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    @Override
    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    @Override
    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    public int getAnoFabricacao() {
        return anoFabricacao;
    }

    public void setAnoFabricacao(int anoFabricacao) {
        this.anoFabricacao = anoFabricacao;
    }

    @Override
    public void exibirDetalhes() {
        System.out.println("=== CARRO ===");
        System.out.println("Marca : " + marca);
        System.out.println("Modelo: " + modelo);
        System.out.println("Ano   : " + anoFabricacao);
        System.out.printf("Preço : R$ %.2f%n", preco);
    }
}
