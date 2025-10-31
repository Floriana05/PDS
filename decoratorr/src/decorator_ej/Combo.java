package decorator_ej;

import decorator_ej.hamburguesas.Hamburguesa;

public class Combo implements ArmadorDeCombos {
    public Hamburguesa armar(Hamburguesa unaHamburguesa){
        System.out.println("Armando combo...");
        unaHamburguesa.getPrecio();
        return unaHamburguesa;
    }
}
