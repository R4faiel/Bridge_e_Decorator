package padraoDecoratorGTA;

public class CargaRapida extends ArmaDecorator{
    public CargaRapida(Arma arma) {
        super(arma);
    }

    @Override
    public String getDescricao() {
        return arma.getDescricao() + "+ Carga rápida";
    }
}
