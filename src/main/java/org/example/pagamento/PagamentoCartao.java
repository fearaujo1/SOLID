package org.example.pagamento;

public class PagamentoCartao implements Pagamento {

    @Override
    public void pagar(double valor) {
        System.out.println("Pagamento com cartão: R$ " + valor);
    }
}