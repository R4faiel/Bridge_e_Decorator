package padraoDecoratorGTA;

public abstract class ArmaDecorator implements Arma{
    protected Arma arma;

    public ArmaDecorator(Arma arma){
        this.arma = arma;
    }

    @Override
    public String getTipo() {
        return arma.getTipo();
    }

    @Override
    public String getDescricao() {
        return arma.getDescricao();
    }
}
