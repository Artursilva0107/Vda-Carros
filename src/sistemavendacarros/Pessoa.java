package sistemavendacarros;

/**
 * Classe abstrata Pessoa
 * Superclasse de Vendedor e Cliente.
 */
public abstract class Pessoa {

    private String nome;

    public Pessoa(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public abstract void exibirDetalhes();
}
