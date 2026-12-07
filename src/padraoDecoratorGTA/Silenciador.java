package padraoDecoratorGTA;

public class Silenciador extends ArmaDecorator{
    public Silenciador(Arma arma) {
        super(arma);
        if (arma.getTipo().equals("Bazuca")){
            throw new IllegalArgumentException("Upgrade inválido para Bazuca");
        }
    }

    @Override
    public String getDescricao() {
        return arma.getDescricao() + "+ Silenciador";
    }
}
