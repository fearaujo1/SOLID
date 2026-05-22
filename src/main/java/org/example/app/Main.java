package org.example.app;

import java.util.Scanner;

import org.example.model.*;
import org.example.pagamento.*;
import org.example.notificacao.*;
import org.example.services.*;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("===== MENU =====");
        System.out.println("1 - Pizza");
        System.out.println("2 - Hamburguer");
        System.out.println("3 - Bebida");
        System.out.print("Escolha um produto: ");

        int opcaoProduto = scanner.nextInt();

        Produto produto = null;

        switch (opcaoProduto) {

            case 1:
                produto = new Pizza("Pizza Calabresa", 45.0);
                break;

            case 2:
                produto = new Hamburguer("X-Bacon", 30.0);
                break;

            case 3:
                produto = new Bebida("Refrigerante", 8.0);
                break;

            default:
                System.out.println("Produto inválido!");
                System.exit(0);
        }

        Pedido pedido = new Pedido(
                1,
                "Felipe",
                produto.getPreco()
        );

        PedidoRepository repository =
                new PedidoRepository();

        repository.salvar(pedido);

        PedidoView view = new PedidoView();

        System.out.println("\n===== PEDIDO =====");

        view.exibir(pedido);

        System.out.println("\n===== PAGAMENTO =====");
        System.out.println("1 - Cartão");
        System.out.println("2 - PIX");
        System.out.println("3 - Dinheiro");
        System.out.print("Escolha o pagamento: ");

        int opcaoPagamento = scanner.nextInt();

        Pagamento pagamento = null;

        switch (opcaoPagamento) {

            case 1:
                pagamento = new PagamentoCartao();
                break;

            case 2:
                pagamento = new PagamentoPix();
                break;

            case 3:
                pagamento = new PagamentoDinheiro();
                break;

            default:
                System.out.println("Pagamento inválido!");
                System.exit(0);
        }

        pagamento.pagar(pedido.getValor());

        System.out.println("\n===== NOTIFICAÇÃO =====");
        System.out.println("1 - Email");
        System.out.println("2 - SMS");
        System.out.println("3 - WhatsApp");
        System.out.print("Escolha a notificação: ");

        int opcaoNotificacao = scanner.nextInt();

        Notificacao notificacao = null;

        switch (opcaoNotificacao) {

            case 1:
                notificacao = new EmailNotificacao();
                break;

            case 2:
                notificacao = new SmsNotificacao();
                break;

            case 3:
                notificacao = new WhatsappNotificacao();
                break;

            default:
                System.out.println("Notificação inválida!");
                System.exit(0);
        }

        SistemaNotificacao sistema =
                new SistemaNotificacao(notificacao);

        sistema.enviarMensagem(
                "Seu pedido foi confirmado!"
        );

        EntregaService entrega = new EntregaService();

        entrega.gerenciarEntrega();

        RelatorioService relatorio =
                new RelatorioService();

        relatorio.gerarRelatorio();

        scanner.close();
    }
}