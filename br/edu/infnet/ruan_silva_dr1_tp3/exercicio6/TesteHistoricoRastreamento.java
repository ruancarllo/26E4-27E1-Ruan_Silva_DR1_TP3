package br.edu.infnet.ruan_silva_dr1_tp3.exercicio6;

import java.util.ArrayList;
import java.util.List;

public class TesteHistoricoRastreamento {
    public static void main(String[] args) {
        PedidoPadrao pedidoPadrao = new PedidoPadrao("ABC1234", 12.5, new Endereco("Rua das Flores, 100", "São Paulo"));
        PedidoExpresso pedidoExpresso = new PedidoExpresso("DEF5678", 30.0, new Endereco("Av. Brasil, 500", "Rio de Janeiro"), 15.00);
        Devolucao devolucao = new Devolucao("GHI9012", "produto avariado");

        pedidoPadrao.registrarEvento("Pedido " + pedidoPadrao.getCodigo() + " separado para despacho");
        pedidoExpresso.registrarEvento("Pedido " + pedidoExpresso.getCodigo() + " saiu para entrega");
        devolucao.registrarEvento("Devolução do pedido " + devolucao.getCodigoPedidoOriginal() + " encaminhada ao estoque");

        List<Rastreavel> itensRastreaveis = new ArrayList<>();
        itensRastreaveis.add(pedidoPadrao);
        itensRastreaveis.add(pedidoExpresso);
        itensRastreaveis.add(devolucao);

        for (Rastreavel item : itensRastreaveis) {
            System.out.println(item.statusAtual());
        }

        System.out.println();
        System.out.println("Histórico completo do pedido " + pedidoPadrao.getCodigo() + ": " + pedidoPadrao.getHistorico().getEventos());
        System.out.println("Histórico completo do pedido " + pedidoExpresso.getCodigo() + ": " + pedidoExpresso.getHistorico().getEventos());
    }
}
