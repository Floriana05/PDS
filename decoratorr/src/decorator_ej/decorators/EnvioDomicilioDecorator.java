package decorator_ej.decorators;

import decorator_ej.ArmadorDeCombos;
import decorator_ej.hamburguesas.Hamburguesa;

public class EnvioDomicilioDecorator extends BaseDecorator{

    public EnvioDomicilioDecorator(ArmadorDeCombos armadorDeCombos){
        super( armadorDeCombos);
    }
    public Hamburguesa armar(Hamburguesa unaHamburguesa){
        Hamburguesa unaHamburguesaYaArmada=super.armar(unaHamburguesa);
        System.out.println("La hamburguesa es con envio");
        unaHamburguesaYaArmada.conEnvioDomicilio();
        return unaHamburguesa;
    }
}
