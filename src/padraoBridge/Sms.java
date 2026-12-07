package padraoBridge;

public class Sms implements CanalDeEnvio{

    @Override
    public void enviar(String mensagem) {
        System.out.println("SMS: " + mensagem);
    }
}
