package br.edu.infnet.ruan_silva_dr1_tp3.exercicio5;

public class Devolucao implements Rastreavel {
    private String codigoPedidoOriginal;
    private String motivo;
    private String statusAtual;

    public Devolucao(String codigoPedidoOriginal, String motivo) {
        this.codigoPedidoOriginal = codigoPedidoOriginal;
        this.motivo = motivo;
        this.statusAtual = "devolução recebida";
    }

    public String getCodigoPedidoOriginal() {
        return codigoPedidoOriginal;
    }

    public String getMotivo() {
        return motivo;
    }

    @Override
    public String statusAtual() {
        return "Devolução do pedido " + codigoPedidoOriginal + " (" + motivo + "): " + statusAtual;
    }
}
