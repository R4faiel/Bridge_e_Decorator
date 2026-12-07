package padraoDecoratorGTA;

public class PenteEstendido extends ArmaDecorator{
    public PenteEstendido(Arma arma) {
        super(arma);

        if (arma.getTipo().equals("Bazuca")){
            throw new IllegalArgumentException("Upgrade inválido para Bazuca");
        }
    }

    @Override
    public String getDescricao() {
        return arma.getDescricao() + "+ Pente estendido";
    }
}
