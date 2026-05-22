package org.example.services;

import org.example.interfaces.Entrega;

public class EntregaService implements Entrega {

    @Override
    public void gerenciarEntrega() {
        System.out.println("Entrega gerenciada!");
    }
}