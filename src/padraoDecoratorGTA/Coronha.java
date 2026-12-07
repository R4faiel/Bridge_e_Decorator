package padraoDecoratorGTA;

public class Coronha extends ArmaDecorator{
    public Coronha(Arma arma) {
        super(arma);

        if (arma.getTipo().equals("Bazuca")){
            throw new IllegalArgumentException("Upgrade inválido para Bazuca");
        }
    }

    @Override
    public String getDescricao() {
        return arma.getDescricao() + "+ Coronha";
    }
}