package sistemavendacarros;

/**
 * Classe Caminhao
 * Implementa a interface Automovel.
 */
public class Caminhao implements Automovel {

    private String marca;
    private String modelo;
    private double preco;
    private double capacidadeCarga; // em toneladas

    public Caminhao(String marca, String modelo, double preco, double capacidadeCarga) {
        this.marca = marca;
        this.modelo = modelo;
        this.preco = preco;
        this.capacidadeCarga = capacidadeCarga;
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

    public double getCapacidadeCarga() {
        return capacidadeCarga;
    }

    public void setCapacidadeCarga(double capacidadeCarga) {
        this.capacidadeCarga = capacidadeCarga;
    }

    @Override
    public void exibirDetalhes() {
        System.out.println("=== CAMINHÃO ===");
        System.out.println("Marca    : " + marca);
        System.out.println("Modelo   : " + modelo);
        System.out.printf("Carga    : %.1f ton%n", capacidadeCarga);
        System.out.printf("Preço    : R$ %.2f%n", preco);
    }
}
