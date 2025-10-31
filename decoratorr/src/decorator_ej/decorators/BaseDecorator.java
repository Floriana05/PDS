package decorator_ej.decorators;
import decorator_ej.ArmadorDeCombos;
import decorator_ej.hamburguesas.Hamburguesa;


public abstract class BaseDecorator implements ArmadorDeCombos {
    private final ArmadorDeCombos armadorDeCombos;

    public BaseDecorator (ArmadorDeCombos armadorDeCombos){
        this.armadorDeCombos=armadorDeCombos;
    }

    public Hamburguesa armar(Hamburguesa unaHamburguesa){
        return armadorDeCombos.armar(unaHamburguesa);
    }
}
