package decorator_ej;

import decorator_ej.decorators.DescuentoEfectivoDecorator;
import decorator_ej.decorators.EnvioDomicilioDecorator;
import decorator_ej.hamburguesas.Hamburguesa;
import decorator_ej.hamburguesas.HamburguesaImpl;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        HamburguesaImpl tasty= new HamburguesaImpl(2,2);
        HamburguesaImpl tasty2= new HamburguesaImpl(1,3);
        HamburguesaImpl tasty3= new HamburguesaImpl(1,5);
        System.out.println();

        System.out.println(">>>Armadora de combos normal");
        ArmadorDeCombos combo = new Combo();

        System.out.println("El precio de la hamburguesa es "+combo.armar(tasty2).getPrecio() );
        System.out.println();

        System.out.println(">>>Armadora de combos normal + envio");
        ArmadorDeCombos comboConEnvio = new EnvioDomicilioDecorator(combo);
        comboConEnvio.armar(tasty2);



        System.out.println();
        System.out.println(">>>Armadora de combos normal + efectivo");
        ArmadorDeCombos comboEnEfectivo = new DescuentoEfectivoDecorator(combo);
        comboEnEfectivo.armar(tasty2);

        System.out.println();
        System.out.println(">>>Armadora de combos normal + efectivo + envio");
        ArmadorDeCombos todoEnUno = new Combo();
        todoEnUno=new DescuentoEfectivoDecorator(todoEnUno);
        todoEnUno=new EnvioDomicilioDecorator(todoEnUno);
        todoEnUno.armar(tasty2);

        System.out.println();
        tasty2.AgregarPaty();
        todoEnUno.armar(tasty2);
    }
}