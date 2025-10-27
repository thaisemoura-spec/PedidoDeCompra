package com.pedido.pedido_de_compra.controller;

import java.util.ArrayList;

import java.util.List;

import com.pedido.pedido_de_compra.model.PedidoCompra;

public class PedidoCompraController {
    private List<PedidoCompra> pedidos = new ArrayList<>();

  
    public void adicionarPedido(PedidoCompra pedido) {
        pedidos.add(pedido);
        System.out.println("Pedido adicionado com sucesso! ID: " + pedido.getIdPedido());
    }

    public void listarPedidos() {
        System.out.println("=== Lista de Pedidos de Compra ===");
        for (PedidoCompra p : pedidos) {
            System.out.println("ID: " + p.getIdPedido() +
                               " | Data: " + p.getIdPedido() +
                               " | Fornecedor: " + p.getFornecedor() +
                               " | Total: R$" + p.getValorTotal());
        }
    }

  
    public PedidoCompra buscarPedidoPorId(int id) {
        for (PedidoCompra p : pedidos) {
            if (p.getIdPedido() == id) {
                return p;
            }
        }
        return null;
    }
}
