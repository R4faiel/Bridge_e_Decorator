package padraoBridge;

public class Whatsapp implements CanalDeEnvio{
    @Override
    public void enviar(String mensagem) {
        System.out.println("WhatsApp: " + mensagem);
    }
}
