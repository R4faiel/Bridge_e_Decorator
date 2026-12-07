package padraoBridge;

public class NotificacaoCobranca extends Notificacao{
    public NotificacaoCobranca(CanalDeEnvio canal) {
        super(canal);
    }

    @Override
    public void notificar(String mensagem) {
        canal.enviar("Cobrança: " + mensagem);
    }
}
