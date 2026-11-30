package com.mycompany.uniaomadeirastestes;

import com.mycompany.uniaomadeirasrefatorado.model.Pedido;
import com.mycompany.uniaomadeirasrefatorado.model.ItemPedido;
import com.mycompany.uniaomadeirasrefatorado.service.PedidoServices;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PedidoServicesTest {

    @Test
    public void deveCalcularDescontoDeDezPorCento() {

        Pedido pedido = new Pedido();

        ItemPedido item = new ItemPedido();
        item.setQuantidade(2);
        item.setValorUnitario(500.00);

        pedido.getItens().add(item);
        pedido.setDescontoPercentual(10);

        PedidoServices service = new PedidoServices();

        double resultado = service.calcularValorFinal(pedido);

        assertEquals(900.00, resultado, 0.001);
    }

    @Test
    public void deveRejeitarDescontoNegativo() {

        Pedido pedido = new Pedido();

        ItemPedido item = new ItemPedido();
        item.setQuantidade(1);
        item.setValorUnitario(100.00);

        pedido.getItens().add(item);
        pedido.setDescontoPercentual(-10);

        PedidoServices service = new PedidoServices();

        assertThrows(IllegalArgumentException.class,
                () -> service.calcularValorFinal(pedido));
    }

    @Test
    public void deveRejeitarDescontoAcimaDeCemPorCento() {

        Pedido pedido = new Pedido();

        ItemPedido item = new ItemPedido();
        item.setQuantidade(1);
        item.setValorUnitario(100.00);

        pedido.getItens().add(item);
        pedido.setDescontoPercentual(150);

        PedidoServices service = new PedidoServices();

        assertThrows(IllegalArgumentException.class,
                () -> service.calcularValorFinal(pedido));
    }
}
