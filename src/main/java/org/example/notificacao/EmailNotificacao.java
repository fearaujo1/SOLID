package org.example.notificacao;

public class EmailNotificacao implements Notificacao {

    @Override
    public void enviarNotificacao() {

    }

    @Override
    public void enviar(String mensagem) {
        System.out.println("Email enviado: " + mensagem);
    }
}