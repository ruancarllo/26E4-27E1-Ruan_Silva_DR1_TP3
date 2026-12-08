package br.edu.infnet.ruan_silva_dr1_tp3.exercicio9;

public class SimulacaoVolumeSemanal {
    private static final String[] DIAS_DA_SEMANA = {"Domingo", "Segunda", "Terça", "Quarta", "Quinta", "Sexta", "Sábado"};

    public static void main(String[] args) {
        int[] pedidosPorDia = {12, 25, 30, 28, 35, 50, 40};

        int[][] pedidosPorDiaETipo = {
            {5, 7},
            {15, 10},
            {18, 12},
            {20, 8},
            {22, 13},
            {30, 20},
            {25, 15}
        };

        System.out.println("Simulação com dados consistentes:");
        exibirResumoSemanal(pedidosPorDia, pedidosPorDiaETipo);

        int[][] pedidosPorDiaETipoComFalha = {
            {5, 7},
            {15, 10},
            {18, 12},
            {20, 8},
            {22, 13},
            {30, 20},
            {25, 10}
        };

        System.out.println();
        System.out.println("Simulação com um valor intencionalmente inconsistente no sábado:");
        exibirResumoSemanal(pedidosPorDia, pedidosPorDiaETipoComFalha);
    }

    public static void exibirResumoSemanal(int[] pedidosPorDia, int[][] pedidosPorDiaETipo) {
        int totalGeral = 0;

        for (int dia = 0; dia < pedidosPorDia.length; dia++) {
            int totalPadrao = pedidosPorDiaETipo[dia][0];
            int totalExpresso = pedidosPorDiaETipo[dia][1];
            int somaPorTipo = totalPadrao + totalExpresso;
            totalGeral += pedidosPorDia[dia];

            String situacao;
            if (somaPorTipo == pedidosPorDia[dia]) {
                situacao = "ok";
            } else {
                situacao = "inconsistente";
            }

            System.out.println(DIAS_DA_SEMANA[dia] + ": padrão " + totalPadrao + " + expresso " + totalExpresso + " = " + somaPorTipo + " | total esperado: " + pedidosPorDia[dia] + " | situação: " + situacao);
        }

        System.out.println("Total geral de pedidos na semana: " + totalGeral);
    }
}
