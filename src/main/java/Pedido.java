public class Pedido {

    private double valorProdutos;
    private boolean clienteVip;
    private String cupom;

    public Pedido(double valorProdutos, boolean clienteVip, String cupom) {
        this.valorProdutos = valorProdutos;
        this.clienteVip = clienteVip;
        this.cupom = cupom;
    }

    public double getValorProdutos() {
        return valorProdutos;
    }

    public boolean isClienteVip() {
        return clienteVip;
    }

    public String getCupom() {
        return cupom;
    }
}
