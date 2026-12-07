package padraoDecoratorGTA;

public class CanoLongo extends ArmaDecorator{
    public CanoLongo(Arma arma) {
        super(arma);

        if (arma.getTipo().equals("Bazuca")){
            throw new IllegalArgumentException("Upgrade inválido para Bazuca");
        }
    }

    @Override
    public String getDescricao() {
        return arma.getDescricao() + "+ Cano Longo";
    }
}