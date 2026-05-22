package org.example.services;

import org.example.model.Pedido;

public class PedidoView {

    public void exibir(Pedido pedido) {
        System.out.println("Pedido: " + pedido.getId());
        System.out.println("Cliente: " + pedido.getCliente());
        System.out.println("Valor: R$ " + pedido.getValor());
    }
}