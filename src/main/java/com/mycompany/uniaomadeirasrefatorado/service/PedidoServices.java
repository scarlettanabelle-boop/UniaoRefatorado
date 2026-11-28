/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.uniaomadeirasrefatorado.service;

import com.mycompany.uniaomadeirasrefatorado.dao.PedidoDAO;
import com.mycompany.uniaomadeirasrefatorado.model.Pedido;
import com.mycompany.uniaomadeirasrefatorado.model.ItemPedido;
import java.util.List;

public class PedidoServices {

    private final PedidoDAO pedidoDAO;

    public PedidoServices() {
        this.pedidoDAO = new PedidoDAO();
    }

    public void salvar(Pedido pedido) {

        validarPedido(pedido);

        double totalFinal = calcularValorFinal(pedido);

        pedido.setValorTotal(totalFinal);

        pedidoDAO.salvar(pedido);
    }

    public double calcularValorFinal(Pedido pedido) {

        if (pedido == null || pedido.getItens() == null
                || pedido.getItens().isEmpty()) {
            throw new IllegalArgumentException(
                    "O pedido precisa ter pelo menos um item."
            );
        }

        double subtotal = 0;

        for (ItemPedido item : pedido.getItens()) {

            if (item == null || item.getQuantidade() <= 0
                    || item.getValorUnitario() <= 0) {
                throw new IllegalArgumentException(
                        "Existe um item inválido no pedido."
                );
            }

            subtotal += item.getTotal();
        }

        double desconto = pedido.getDescontoPercentual();

        if (desconto < 0 || desconto > 100) {
            throw new IllegalArgumentException(
                    "O desconto deve estar entre 0 e 100%."
            );
        }

        double valorDesconto = subtotal * (desconto / 100);

        return subtotal - valorDesconto;
    }

    public List<Pedido> listar() {
        return pedidoDAO.listar();
    }

    public List<Pedido> buscarPorCliente(String nome) {

        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException(
                    "Informe o nome do cliente para pesquisar."
            );
        }

        return pedidoDAO.buscarPorCliente(nome.trim());
    }

    public void excluir(int id) {

        if (id <= 0) {
            throw new IllegalArgumentException(
                    "ID do pedido inválido."
            );
        }

        pedidoDAO.excluir(id);
    }

    private void validarPedido(Pedido pedido) {

        if (pedido == null) {
            throw new IllegalArgumentException(
                    "Os dados do pedido são obrigatórios."
            );
        }

        if (pedido.getCliente() == null
                || pedido.getCliente().getId() <= 0) {
            throw new IllegalArgumentException(
                    "Selecione um cliente válido."
            );
        }

        if (pedido.getItens() == null || pedido.getItens().isEmpty()) {
            throw new IllegalArgumentException(
                    "O pedido precisa ter pelo menos um item."
            );
        }

        for (ItemPedido item : pedido.getItens()) {

            if (item == null) {
                throw new IllegalArgumentException(
                        "Existe um item inválido no pedido."
                );
            }

            if (item.getProduto() == null
                    || item.getProduto().getId() <= 0) {
                throw new IllegalArgumentException(
                        "Selecione um produto válido."
                );
            }

            if (item.getQuantidade() <= 0) {
                throw new IllegalArgumentException(
                        "A quantidade deve ser maior que zero."
                );
            }

            if (item.getValorUnitario() <= 0) {
                throw new IllegalArgumentException(
                        "O valor unitário deve ser maior que zero."
                );
            }
        }
    }
}
