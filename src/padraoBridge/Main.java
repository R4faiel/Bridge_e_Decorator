package padraoBridge;

public class Main {
    public static void main(String[] args) {
        Notificacao simples = new NotificacaoSimples(new Whatsapp());
        Notificacao urgente = new NotificacaoUrgente(new Email());
        Notificacao cobranca = new NotificacaoCobranca(new Sms());

        simples.notificar("Enviando uma notificação simples");
        urgente.notificar("Enviando uma notificcação urgente");
        cobranca.notificar("Enviando uma notificação de cobrança");
    }
}