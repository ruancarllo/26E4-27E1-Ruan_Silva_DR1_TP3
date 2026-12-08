package br.edu.infnet.ruan_silva_dr1_tp3.exercicio5;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public abstract class Pedido {
    private static final DateTimeFormatter FORMATO_DATA_HORA = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");

    private String codigo;
    private double peso;
    private Endereco endereco;
    private LocalDateTime dataHoraCriacao;
    private String statusAtual;

    public Pedido(String codigo, double peso, Endereco endereco) {
        this.codigo = codigo;
        this.peso = peso;
        this.endereco = endereco;
        this.dataHoraCriacao = LocalDateTime.now();
        this.statusAtual = "em processamento";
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

    protected String getStatusAtual() {
        return statusAtual;
    }

    public String getDescricaoCompleta() {
        String dataHoraFormatada = dataHoraCriacao.format(FORMATO_DATA_HORA);
        return "Pedido " + codigo + " | peso: " + peso + " kg | endereço: " + endereco + " | criado em: " + dataHoraFormatada;
    }

    public abstract double calcularCustoTotal();
}
