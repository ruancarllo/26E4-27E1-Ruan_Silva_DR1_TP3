package br.edu.infnet.ruan_silva_dr1_tp3.exercicio5;

public class PedidoPadrao extends Pedido implements Rastreavel {
    private static final double VALOR_POR_QUILO = 2.50;

    public PedidoPadrao(String codigo, double peso, Endereco endereco) {
        super(codigo, peso, endereco);
    }

    @Override
    public double calcularCustoTotal() {
        return getPeso() * VALOR_POR_QUILO;
    }

    @Override
    public String statusAtual() {
        return "Pedido padrão " + getCodigo() + ": " + getStatusAtual();
    }
}
