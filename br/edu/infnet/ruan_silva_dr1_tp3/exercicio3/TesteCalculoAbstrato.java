package br.edu.infnet.ruan_silva_dr1_tp3.exercicio3;

public class TesteCalculoAbstrato {
    public static void main(String[] args) {
        Pedido pedidoPadrao = new PedidoPadrao("ABC1234", 12.5, new Endereco("Rua das Flores, 100", "São Paulo"));
        Pedido pedidoExpresso = new PedidoExpresso("DEF5678", 30.0, new Endereco("Av. Brasil, 500", "Rio de Janeiro"), 15.00);

        System.out.println(pedidoPadrao.getDescricaoCompleta() + " | custo total: " + pedidoPadrao.calcularCustoTotal());
        System.out.println(pedidoExpresso.getDescricaoCompleta() + " | custo total: " + pedidoExpresso.calcularCustoTotal());
    }
}
