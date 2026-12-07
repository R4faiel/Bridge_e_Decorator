package padraoBridge;

public class Email implements CanalDeEnvio{
    @Override
    public void enviar(String mensagem) {
        System.out.println("E-mail: "+ mensagem);
    }
}
