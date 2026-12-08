package br.edu.infnet.ruan_silva_dr1_tp3.exercicio5;

public class PedidoExpresso extends Pedido implements Rastreavel {
    private static final double VALOR_POR_QUILO = 2.50;

    private double taxaUrgencia;

    public PedidoExpresso(String codigo, double peso, Endereco endereco, double taxaUrgencia) {
        super(codigo, peso, endereco);
        this.taxaUrgencia = taxaUrgencia;
    }

    public double getTaxaUrgencia() {
        return taxaUrgencia;
    }

    @Override
    public double calcularCustoTotal() {
        return getPeso() * VALOR_POR_QUILO + taxaUrgencia;
    }

    @Override
    public String statusAtual() {
        return "Pedido expresso " + getCodigo() + ": " + getStatusAtual();
    }
}
