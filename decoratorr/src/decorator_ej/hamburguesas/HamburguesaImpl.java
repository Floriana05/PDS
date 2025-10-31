package decorator_ej.hamburguesas;

public class HamburguesaImpl implements Hamburguesa{
    private double precio;
    private int contadorPatys;
    private int contadorAderezos;
    private boolean envio;
    private boolean efectivo;

    public HamburguesaImpl (int contadorPatys, int contadorAderezos){
        this.contadorPatys=contadorPatys;
        this.contadorAderezos=contadorAderezos;
    }


    public double getPrecio(){
        precio=contadorPatys*100 + contadorAderezos*50;
        return precio;
    }

    public int getCantidadPatys(){
        return contadorPatys;
    }

    public int getCantidadAderezos(){
        return contadorAderezos;
    }

    public int AgregarPaty(){
        contadorPatys+=1;
        return contadorPatys;

    }

    public int quitarPaty(){
        if (contadorPatys>0){
            contadorPatys-=1;
            return contadorPatys;
        }
        else{
            System.out.println("No se puede tener una hamburguesa sin paty");
            return contadorPatys;
        }

    }

    public int AgregarAderezo(){
        contadorAderezos+=1;
        return contadorAderezos;
    }

    public int quitarAderezo(){
        contadorAderezos-=1;
        return contadorAderezos;
    }

    public void conEnvioDomicilio(){
        precio=precio+(precio*0.05);
        System.out.println("El precio de la hamburguesa con envio es: "+ precio);
        envio=true;

    }

    public void pagoEnEfectivo(){
        precio=precio-(precio*0.1);
        System.out.println("El precio de la hamburguesa con efectivo es: "+ precio);
        efectivo=true;
    }
}
