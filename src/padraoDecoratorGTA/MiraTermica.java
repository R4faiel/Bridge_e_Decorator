package padraoDecoratorGTA;

public class MiraTermica extends ArmaDecorator {
    public MiraTermica(Arma arma) {
        super(arma);

        if (arma.getTipo().equals("Bazuca")){
            throw new IllegalArgumentException("Upgrade inválido para Bazuca");
        }
    }

    @Override
    public String getDescricao() {
        return arma.getDescricao() + "+ Mira Termica";
    }
}
