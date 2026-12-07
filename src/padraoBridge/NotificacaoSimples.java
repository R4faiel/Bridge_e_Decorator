package padraoBridge;

public class NotificacaoSimples extends Notificacao{

    public NotificacaoSimples(CanalDeEnvio canal) {
        super(canal);
    }

    @Override
    public void notificar(String mensagem) {
        canal.enviar(mensagem);
    }
}
