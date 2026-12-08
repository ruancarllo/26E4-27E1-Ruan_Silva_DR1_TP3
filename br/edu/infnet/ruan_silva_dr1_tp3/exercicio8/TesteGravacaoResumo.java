package br.edu.infnet.ruan_silva_dr1_tp3.exercicio8;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class TesteGravacaoResumo {
    public static void main(String[] args) {
        List<Pedido> pedidosDoDia = new ArrayList<>();
        pedidosDoDia.add(new PedidoPadrao("ABC1234", 12.5, new Endereco("Rua das Flores, 100", "São Paulo")));
        pedidosDoDia.add(new PedidoExpresso("DEF5678", 30.0, new Endereco("Av. Brasil, 500", "Rio de Janeiro"), 15.00));

        try {
            GravadorResumoPedidos.gravarResumoDiario(pedidosDoDia, "resumo_diario.txt");
            System.out.println("Resumo diário gravado com sucesso em resumo_diario.txt.");
        } catch (IOException e) {
            System.out.println("Falha ao gravar o resumo diário: " + e.getMessage());
        }

        List<Pedido> pedidosComFalha = new ArrayList<>();
        pedidosComFalha.add(new PedidoPadrao("GHI9012", 8.2, new Endereco("Rua da Bahia, 20", "Belo Horizonte")));
        pedidosComFalha.add(null);
        pedidosComFalha.add(new PedidoExpresso("JKL3456", 5.0, new Endereco("Av. Paulista, 1000", "São Paulo"), 10.00));

        try {
            GravadorResumoPedidos.gravarResumoDiario(pedidosComFalha, "resumo_diario_com_falha.txt");
            System.out.println("Resumo diário com falha gravado com sucesso.");
        } catch (NullPointerException e) {
            System.out.println("Falha durante a escrita: havia um pedido nulo na lista, depois que o arquivo já tinha sido aberto e uma linha já tinha sido escrita. Mesmo assim, o try-with-resources fechou o BufferedWriter automaticamente antes de propagar a exceção, sem exigir um bloco finally para isso.");
        } catch (IOException e) {
            System.out.println("Falha ao gravar o resumo diário: " + e.getMessage());
        }
    }
}
