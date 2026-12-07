package padraoDecoratorGTA;

public class CanoCurto extends ArmaDecorator{
    public CanoCurto(Arma arma) {
        super(arma);

        if (arma.getTipo().equals("Bazuca")){
            throw new IllegalArgumentException("Upgrade inválido para Bazuca");
        }
    }

    @Override
    public String getDescricao() {
        return arma.getDescricao() + "+ Cano Curto";
    }
}