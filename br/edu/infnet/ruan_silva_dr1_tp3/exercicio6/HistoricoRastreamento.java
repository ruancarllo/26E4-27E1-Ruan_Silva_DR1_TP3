package br.edu.infnet.ruan_silva_dr1_tp3.exercicio6;

import java.util.ArrayList;
import java.util.List;

public class HistoricoRastreamento {
    private List<String> eventos;

    public HistoricoRastreamento() {
        this.eventos = new ArrayList<>();
    }

    public void registrarEvento(String evento) {
        eventos.add(evento);
    }

    public List<String> getEventos() {
        return eventos;
    }

    public String statusAtual() {
        if (eventos.isEmpty()) {
            return "nenhum evento registrado";
        }
        return eventos.get(eventos.size() - 1);
    }
}
