package decorator_ej.hamburguesas;

public interface Hamburguesa {


    int AgregarPaty();

    int quitarPaty();

    int AgregarAderezo();

    int quitarAderezo();

    int getCantidadPatys();

    void conEnvioDomicilio();

    void pagoEnEfectivo();

    double getPrecio();

    int getCantidadAderezos();

}
