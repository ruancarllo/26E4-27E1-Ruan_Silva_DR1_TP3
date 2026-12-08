package br.edu.infnet.ruan_silva_dr1_tp3.exercicio4;

import java.util.ArrayList;
import java.util.List;

public class TesteDespachoPolimorfico {
    public static void main(String[] args) {
        List<Pedido> pedidosDoDia = new ArrayList<>();
        pedidosDoDia.add(new PedidoPadrao("ABC1234", 12.5, new Endereco("Rua das Flores, 100", "São Paulo")));
        pedidosDoDia.add(new PedidoExpresso("DEF5678", 30.0, new Endereco("Av. Brasil, 500", "Rio de Janeiro"), 15.00));
        pedidosDoDia.add(new PedidoPadrao("GHI9012", 8.2, new Endereco("Rua da Bahia, 20", "Belo Horizonte")));
        pedidosDoDia.add(new PedidoExpresso("JKL3456", 5.0, new Endereco("Av. Paulista, 1000", "São Paulo"), 10.00));

        double custoTotal = 0.0;
        for (Pedido pedido : pedidosDoDia) {
            custoTotal += pedido.calcularCustoTotal();
        }

        System.out.println("Custo total de todos os pedidos: " + custoTotal);
        System.out.println("A chamada pedido.calcularCustoTotal() escolheu a implementação correta para cada objeto porque, em tempo de execução, a JVM consulta o tipo real do objeto apontado pela referência Pedido, e não o tipo declarado da variável, por isso nenhum if ou instanceof foi necessário.");
    }
}
