package br.edu.infnet.ruan_silva_dr1_tp3.exercicio2;

public class TestePedidoAbstrato {
    public static void main(String[] args) {
        PedidoPadrao pedidoPadrao = new PedidoPadrao("ABC1234", 12.5, new Endereco("Rua das Flores, 100", "São Paulo"));
        PedidoExpresso pedidoExpresso = new PedidoExpresso("DEF5678", 30.0, new Endereco("Av. Brasil, 500", "Rio de Janeiro"), 15.00);

        System.out.println(pedidoPadrao.getDescricaoCompleta() + " | custo total: " + pedidoPadrao.calcularCustoTotal());
        System.out.println(pedidoExpresso.getDescricaoCompleta() + " | custo total: " + pedidoExpresso.calcularCustoTotal());

        // Pedido pedidoInvalido = new Pedido("GHI9012", 10.0, new Endereco("Rua Nova, 50", "Curitiba"));
        // Erro de compilação esperado: "Pedido is abstract; cannot be instantiated". Uma classe abstrata
        // não pode ser instanciada diretamente com "new", só suas subclasses concretas, como
        // PedidoPadrao e PedidoExpresso, podem.
    }
}
