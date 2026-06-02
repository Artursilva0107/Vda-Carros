package sistemavendacarros;

/**
 * Classe Cliente
 * Herda de Pessoa.
 */
public class Cliente extends Pessoa {

    private int codCli;

    public Cliente(String nome, int codCli) {
        super(nome);
        this.codCli = codCli;
    }

    public int getCodCli() {
        return codCli;
    }

    public void setCodCli(int codCli) {
        this.codCli = codCli;
    }

    @Override
    public void exibirDetalhes() {
        System.out.println("=== CLIENTE ===");
        System.out.println("Nome   : " + getNome());
        System.out.println("CodCli : " + codCli);
    }
}
