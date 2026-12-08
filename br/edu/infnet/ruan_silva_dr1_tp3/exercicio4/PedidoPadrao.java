package br.edu.infnet.ruan_silva_dr1_tp3.exercicio4;

public class PedidoPadrao extends Pedido {
    private static final double VALOR_POR_QUILO = 2.50;

    public PedidoPadrao(String codigo, double peso, Endereco endereco) {
        super(codigo, peso, endereco);
    }

    @Override
    public double calcularCustoTotal() {
        return getPeso() * VALOR_POR_QUILO;
    }
}
