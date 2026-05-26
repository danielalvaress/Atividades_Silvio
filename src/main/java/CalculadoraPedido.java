public class CalculadoraPedido {

    public double calcularTotal(Pedido pedido) {

        double total = pedido.getValorProdutos();

        if ("PROMO10".equalsIgnoreCase(pedido.getCupom())) {
            total *= 0.90;
        }

        if (pedido.isClienteVip()) {
            total *= 0.95;
        }

        if (total < 150) {
            total += 20;
        }

        return total;
    }
}
