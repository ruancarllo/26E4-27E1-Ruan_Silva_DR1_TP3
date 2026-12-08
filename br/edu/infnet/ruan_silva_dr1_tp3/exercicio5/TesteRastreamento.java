package br.edu.infnet.ruan_silva_dr1_tp3.exercicio5;

import java.util.ArrayList;
import java.util.List;

public class TesteRastreamento {
    public static void main(String[] args) {
        List<Rastreavel> itensRastreaveis = new ArrayList<>();
        itensRastreaveis.add(new PedidoPadrao("ABC1234", 12.5, new Endereco("Rua das Flores, 100", "São Paulo")));
        itensRastreaveis.add(new PedidoExpresso("DEF5678", 30.0, new Endereco("Av. Brasil, 500", "Rio de Janeiro"), 15.00));
        itensRastreaveis.add(new Devolucao("ABC1234", "produto avariado"));

        for (Rastreavel item : itensRastreaveis) {
            System.out.println(item.statusAtual());
        }
    }
}
