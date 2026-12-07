package padraoBridge;

public abstract class Notificacao {
    protected CanalDeEnvio canal;

    public Notificacao(CanalDeEnvio canal){
        this.canal = canal;
    }

    public abstract void notificar (String mensagem);
}
