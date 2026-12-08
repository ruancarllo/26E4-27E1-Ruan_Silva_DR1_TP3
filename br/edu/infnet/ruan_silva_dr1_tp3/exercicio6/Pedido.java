package br.edu.infnet.ruan_silva_dr1_tp3.exercicio6;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public abstract class Pedido {
    private static final DateTimeFormatter FORMATO_DATA_HORA = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");

    private String codigo;
    private double peso;
    private Endereco endereco;
    private LocalDateTime dataHoraCriacao;
    private HistoricoRastreamento historico;

    public Pedido(String codigo, double peso, Endereco endereco) {
        this.codigo = codigo;
        this.peso = peso;
        this.endereco = endereco;
        this.dataHoraCriacao = LocalDateTime.now();
        this.historico = new HistoricoRastreamento();
        this.historico.registrarEvento("Pedido " + codigo + " criado");
    }

    public String getCodigo() {
        return codigo;
    }

    public double getPeso() {
        return peso;
    }

    public Endereco getEndereco() {
        return endereco;
    }

    public LocalDateTime getDataHoraCriacao() {
        return dataHoraCriacao;
    }

    protected HistoricoRastreamento getHistorico() {
        return historico;
    }

    public void registrarEvento(String evento) {
        historico.registrarEvento(evento);
    }

    public String getDescricaoCompleta() {
        String dataHoraFormatada = dataHoraCriacao.format(FORMATO_DATA_HORA);
        return "Pedido " + codigo + " | peso: " + peso + " kg | endereço: " + endereco + " | criado em: " + dataHoraFormatada;
    }

    public abstract double calcularCustoTotal();
}
