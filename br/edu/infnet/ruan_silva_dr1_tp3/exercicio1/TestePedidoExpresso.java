package br.edu.infnet.ruan_silva_dr1_tp3.exercicio1;

public class TestePedidoExpresso {
    public static void main(String[] args) {
        PedidoExpresso primeiroPedido = new PedidoExpresso("ABC1234", 12.5, new Endereco("Rua das Flores, 100", "São Paulo"), 8.00);
        PedidoExpresso segundoPedido = new PedidoExpresso("DEF5678", 30.0, new Endereco("Av. Brasil, 500", "Rio de Janeiro"), 15.00);

        System.out.println(primeiroPedido.getDescricaoCompleta() + " | custo total: " + primeiroPedido.calcularCustoTotal());
        System.out.println(segundoPedido.getDescricaoCompleta() + " | custo total: " + segundoPedido.calcularCustoTotal());
    }
}
