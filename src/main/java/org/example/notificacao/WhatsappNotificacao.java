package org.example.notificacao;

public class WhatsappNotificacao implements Notificacao {

    @Override
    public void enviar(String mensagem) {
        System.out.println("WhatsApp enviado: " + mensagem);
    }

    @Override
    public void enviarNotificacao() {
        System.out.println("Notificação enviada!");
    }
}