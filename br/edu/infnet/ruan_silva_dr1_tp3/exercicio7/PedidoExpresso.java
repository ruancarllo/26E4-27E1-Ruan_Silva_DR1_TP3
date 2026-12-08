package br.edu.infnet.ruan_silva_dr1_tp3.exercicio7;

public class PedidoExpresso extends Pedido {
    private static final double VALOR_POR_QUILO = 2.50;

    private double taxaUrgencia;

    public PedidoExpresso(String codigo, double peso, Endereco endereco, double taxaUrgencia) throws DestinoInvalidoException {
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
}
