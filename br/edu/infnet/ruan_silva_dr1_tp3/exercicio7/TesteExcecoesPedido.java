package br.edu.infnet.ruan_silva_dr1_tp3.exercicio7;

public class TesteExcecoesPedido {
    public static void main(String[] args) {
        try {
            Pedido pedidoComPesoInvalido = new PedidoPadrao("ABC1234", -5.0, new Endereco("Rua das Flores, 100", "São Paulo"));
            System.out.println("Pedido criado: " + pedidoComPesoInvalido.getDescricaoCompleta());
        } catch (IllegalArgumentException e) {
            System.out.println("Erro de peso: " + e.getMessage());
        } catch (DestinoInvalidoException e) {
            System.out.println("Erro de destino: " + e.getMessage());
        } finally {
            System.out.println("Tentativa de criação do pedido ABC1234 concluída.");
        }

        try {
            Pedido pedidoComDestinoInvalido = new PedidoPadrao("DEF5678", 10.0, new Endereco("Rua Nova, 50", "Curitiba"));
            System.out.println("Pedido criado: " + pedidoComDestinoInvalido.getDescricaoCompleta());
        } catch (IllegalArgumentException e) {
            System.out.println("Erro de peso: " + e.getMessage());
        } catch (DestinoInvalidoException e) {
            System.out.println("Erro de destino: " + e.getMessage());
        } finally {
            System.out.println("Tentativa de criação do pedido DEF5678 concluída.");
        }

        try {
            Pedido pedidoValido = new PedidoExpresso("GHI9012", 8.2, new Endereco("Av. Brasil, 500", "Rio de Janeiro"), 12.00);
            System.out.println("Pedido criado: " + pedidoValido.getDescricaoCompleta());
        } catch (IllegalArgumentException e) {
            System.out.println("Erro de peso: " + e.getMessage());
        } catch (DestinoInvalidoException e) {
            System.out.println("Erro de destino: " + e.getMessage());
        } finally {
            System.out.println("Tentativa de criação do pedido GHI9012 concluída.");
        }
    }
}
