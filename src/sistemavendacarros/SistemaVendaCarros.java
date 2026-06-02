package sistemavendacarros;

import java.util.ArrayList;
import java.util.List;

/**
 * Classe principal - Sistema Venda de Carros
 * Demonstra os casos de uso: Realizar Venda, Mostrar Cliente, Manter Produto.
 */
public class SistemaVendaCarros {

    // Listas simulando repositórios
    static List<Cliente> clientes = new ArrayList<>();
    static List<Automovel> automoveis = new ArrayList<>();
    static List<Venda> vendas = new ArrayList<>();

    public static void main(String[] args) {

        // ── Manter Produto (cadastrar automóveis) ──────────────────────────
        System.out.println("\n>>> MANTER PRODUTO <<<");
        Carro carro1 = new Carro("Toyota", "Corolla", 120000.00, 2023);
        Carro carro2 = new Carro("Honda", "Civic", 110000.00, 2023);
        Caminhao caminhao1 = new Caminhao("Volvo", "FH 460", 550000.00, 25.0);

        automoveis.add(carro1);
        automoveis.add(carro2);
        automoveis.add(caminhao1);

        System.out.println("Produtos cadastrados:");
        for (Automovel a : automoveis) {
            a.exibirDetalhes();
            System.out.println();
        }

        // ── Mostrar Cliente (cadastrar e exibir clientes) ──────────────────
        System.out.println("\n>>> MOSTRAR CLIENTES <<<");
        Cliente cliente1 = new Cliente("Ana Paula", 1001);
        Cliente cliente2 = new Cliente("Carlos Souza", 1002);

        clientes.add(cliente1);
        clientes.add(cliente2);

        for (Cliente c : clientes) {
            c.exibirDetalhes();
            System.out.println();
        }

        // ── Vendedor responsável ───────────────────────────────────────────
        Vendedor vendedor = new Vendedor("João Vendas", 501);
        System.out.println("Vendedor responsável:");
        vendedor.exibirDetalhes();
        System.out.println();

        // ── Realizar Venda ─────────────────────────────────────────────────
        System.out.println("\n>>> REALIZAR VENDA <<<");
        Venda venda1 = new Venda(cliente1, carro1, 1);
        venda1.realizarVenda();
        vendas.add(venda1);

        System.out.println();

        Venda venda2 = new Venda(cliente2, caminhao1, 2);
        venda2.realizarVenda();
        vendas.add(venda2);

        // ── Resumo geral ───────────────────────────────────────────────────
        System.out.println("\n>>> RESUMO DE VENDAS <<<");
        System.out.println("Total de vendas realizadas: " + vendas.size());
        double totalArrecadado = 0;
        for (Venda v : vendas) {
            totalArrecadado += v.getPgo();
        }
        System.out.printf("Total arrecadado          : R$ %.2f%n", totalArrecadado);
    }
}
