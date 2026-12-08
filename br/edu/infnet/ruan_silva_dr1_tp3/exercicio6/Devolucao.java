package br.edu.infnet.ruan_silva_dr1_tp3.exercicio6;

public class Devolucao implements Rastreavel {
    private String codigoPedidoOriginal;
    private String motivo;
    private HistoricoRastreamento historico;

    public Devolucao(String codigoPedidoOriginal, String motivo) {
        this.codigoPedidoOriginal = codigoPedidoOriginal;
        this.motivo = motivo;
        this.historico = new HistoricoRastreamento();
        this.historico.registrarEvento("Devolução do pedido " + codigoPedidoOriginal + " recebida: " + motivo);
    }

    public String getCodigoPedidoOriginal() {
        return codigoPedidoOriginal;
    }

    public String getMotivo() {
        return motivo;
    }

    public void registrarEvento(String evento) {
        historico.registrarEvento(evento);
    }

    @Override
    public String statusAtual() {
        return historico.statusAtual();
    }
}
