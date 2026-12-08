package br.edu.infnet.ruan_silva_dr1_tp3.exercicio7;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public abstract class Pedido {
    private static final DateTimeFormatter FORMATO_DATA_HORA = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
    private static final String[] CIDADES_ATENDIDAS = {"São Paulo", "Rio de Janeiro", "Belo Horizonte"};

    private String codigo;
    private double peso;
    private Endereco endereco;
    private LocalDateTime dataHoraCriacao;

    public Pedido(String codigo, double peso, Endereco endereco) throws DestinoInvalidoException {
        if (peso <= 0) {
            throw new IllegalArgumentException("O peso do pedido deve ser maior que zero.");
        }

        if (!cidadeAtendida(endereco.getCidade())) {
            throw new DestinoInvalidoException("A cidade \"" + endereco.getCidade() + "\" não está na lista de destinos atendidos.");
        }

        this.codigo = codigo;
        this.peso = peso;
        this.endereco = endereco;
        this.dataHoraCriacao = LocalDateTime.now();
    }

    private static boolean cidadeAtendida(String cidade) {
        for (String cidadeAtendida : CIDADES_ATENDIDAS) {
            if (cidadeAtendida.equalsIgnoreCase(cidade)) {
                return true;
            }
        }
        return false;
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

    public String getDescricaoCompleta() {
        String dataHoraFormatada = dataHoraCriacao.format(FORMATO_DATA_HORA);
        return "Pedido " + codigo + " | peso: " + peso + " kg | endereço: " + endereco + " | criado em: " + dataHoraFormatada;
    }

    public abstract double calcularCustoTotal();
}
