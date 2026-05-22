package org.example.notificacao;

public class SistemaNotificacao {

    private Notificacao notificacao;

    public SistemaNotificacao(Notificacao notificacao) {
        this.notificacao = notificacao;
    }

    public void enviarMensagem(String mensagem) {
        notificacao.enviar(mensagem);
    }
}