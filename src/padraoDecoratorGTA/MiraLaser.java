package padraoDecoratorGTA;

public class MiraLaser extends ArmaDecorator{
    public MiraLaser(Arma arma) {
        super(arma);

        if (arma.getTipo().equals("Bazuca")){
            throw new IllegalArgumentException("Upgrade inválido para Bazuca");
        }
    }

    @Override
    public String getDescricao() {
        return arma.getDescricao() + "+ Mira Laser";
    }
}