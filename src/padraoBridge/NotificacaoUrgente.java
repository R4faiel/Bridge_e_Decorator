package padraoBridge;

public class NotificacaoUrgente extends Notificacao{
    public NotificacaoUrgente(CanalDeEnvio canal) {
        super(canal);
    }

    @Override
    public void notificar(String mensagem) {
        canal.enviar("Urgente: " + mensagem);
    }
}
