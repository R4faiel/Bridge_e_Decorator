package padraoDecoratorGTA;

public class Mira extends ArmaDecorator{
    public Mira(Arma arma) {
        super(arma);
    }

    @Override
    public String getDescricao() {
        return arma.getDescricao() + "+ Mira";
    }
}
