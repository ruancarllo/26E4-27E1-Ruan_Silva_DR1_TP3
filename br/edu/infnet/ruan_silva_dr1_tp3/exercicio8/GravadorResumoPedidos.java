package br.edu.infnet.ruan_silva_dr1_tp3.exercicio8;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

public class GravadorResumoPedidos {
    public static void gravarResumoDiario(List<Pedido> pedidos, String caminhoArquivo) throws IOException {
        try (BufferedWriter escritor = new BufferedWriter(new FileWriter(caminhoArquivo))) {
            for (Pedido pedido : pedidos) {
                escritor.write(pedido.getDescricaoCompleta());
                escritor.newLine();
            }
        }
    }
}
