package padraoDecoratorGTA;

public class Empunhadora extends ArmaDecorator{
    public Empunhadora(Arma arma) {
        super(arma);

        if (arma.getTipo().equals("Bazuca")){
            throw new IllegalArgumentException("Upgrade inválido para Bazuca");
        }
    }

    @Override
    public String getDescricao() {
        return arma.getDescricao() + "+ Empunhadora";
    }
}