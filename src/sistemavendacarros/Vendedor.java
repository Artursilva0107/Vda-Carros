package sistemavendacarros;

/**
 * Classe Vendedor
 * Herda de Pessoa.
 */
public class Vendedor extends Pessoa {

    private int codFunc;

    public Vendedor(String nome, int codFunc) {
        super(nome);
        this.codFunc = codFunc;
    }

    public int getCodFunc() {
        return codFunc;
    }

    public void setCodFunc(int codFunc) {
        this.codFunc = codFunc;
    }

    @Override
    public void exibirDetalhes() {
        System.out.println("=== VENDEDOR ===");
        System.out.println("Nome    : " + getNome());
        System.out.println("CodFunc : " + codFunc);
    }
}
