import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class CalculadoraPedidoTest {

    @Test
    void deveCobrarFreteQuandoPedidoForMenorQue150() {
        CalculadoraPedido calculadora = new CalculadoraPedido();
        Pedido pedido = new Pedido(100.00, false, null);

        double total = calculadora.calcularTotal(pedido);

        assertEquals(120.00, total, 0.01);
    }

    @Test
    void deveDarFreteGratisQuandoPedidoForIgualA150() {
        CalculadoraPedido calculadora = new CalculadoraPedido();
        Pedido pedido = new Pedido(150.00, false, null);

        double total = calculadora.calcularTotal(pedido);

        assertEquals(150.00, total, 0.01);
    }

    @Test
    void deveAplicarDescontoParaClienteVip() {
        CalculadoraPedido calculadora = new CalculadoraPedido();
        Pedido pedido = new Pedido(200.00, true, null);

        double total = calculadora.calcularTotal(pedido);

        assertEquals(190.00, total, 0.01);
    }

    @Test
    void deveAplicarCupomPromo10() {
        CalculadoraPedido calculadora = new CalculadoraPedido();
        Pedido pedido = new Pedido(200.00, false, "PROMO10");

        double total = calculadora.calcularTotal(pedido);

        assertEquals(180.00, total, 0.01);
    }

    @Test
    void deveAplicarCupomEdescontoVip() {
        CalculadoraPedido calculadora = new CalculadoraPedido();
        Pedido pedido = new Pedido(200.00, true, "PROMO10");

        double total = calculadora.calcularTotal(pedido);

        assertEquals(171.00, total, 0.01);
    }

    @Test
    void deveCobrarFreteQuandoCupomReduzValorAbaixoDe150() {
        CalculadoraPedido calculadora = new CalculadoraPedido();
        Pedido pedido = new Pedido(160.00, false, "PROMO10");

        double total = calculadora.calcularTotal(pedido);

        assertEquals(164.00, total, 0.01);
    }
}
