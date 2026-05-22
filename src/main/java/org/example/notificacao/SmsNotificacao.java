package org.example.notificacao;

public class SmsNotificacao implements Notificacao {

    @Override
    public void enviar(String mensagem) {
        System.out.println("SMS enviado: " + mensagem);
    }

    @Override
    public void enviarNotificacao() {
        System.out.println("Notificação enviada!");
    }

}
