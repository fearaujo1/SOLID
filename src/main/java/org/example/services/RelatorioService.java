package org.example.services;

import org.example.interfaces.Relatorio;

public class RelatorioService implements Relatorio {

    @Override
    public void gerarRelatorio() {
        System.out.println("Relatório gerado!");
    }
}