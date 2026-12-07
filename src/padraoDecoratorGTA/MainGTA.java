package padraoDecoratorGTA;

public class MainGTA {
    public static void main(String[] args) {

        Arma pistola = new Pistola();
        pistola = new Silenciador(pistola);
        pistola = new Mira(pistola);
        pistola = new MiraLaser(pistola);
        pistola = new AnimacaoMegaTiro(pistola);
        pistola = new PenteEstendido(pistola);
        System.out.println(pistola.getDescricao());

        Arma bazuca = new Bazuca();
        bazuca = new AnimacaoMegaTiro(bazuca);
        bazuca = new Camuflagem(bazuca);
        System.out.println(bazuca.getDescricao());

        Arma metralhadora = new Metralhadora();
        metralhadora = new Mira(metralhadora);
        metralhadora = new MiraTermica(metralhadora);
        metralhadora = new MiraLaser(metralhadora);
        metralhadora = new Coronha(metralhadora);
        metralhadora = new Empunhadora(metralhadora);
        metralhadora = new AnimacaoMegaTiro(metralhadora);
        metralhadora = new PenteEstendido(metralhadora);
        System.out.println(metralhadora.getDescricao());

        Arma shotgun = new Shotgun();
        shotgun = new CanoCurto(shotgun);
        shotgun = new CanoLongo(shotgun);
        shotgun = new PenteEstendido(shotgun);
        shotgun = new Coronha(shotgun);
        System.out.println(shotgun.getDescricao());

        try {
            bazuca = new Silenciador(bazuca);
        } catch (IllegalArgumentException e){
            System.out.println(e.getMessage());
        }
    }
}
