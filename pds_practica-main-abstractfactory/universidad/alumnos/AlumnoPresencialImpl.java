package universidad.alumnos;

public class AlumnoPresencialImpl implements Alumno {
    String nombre;
    public AlumnoPresencialImpl(String nombre){
        this.nombre=nombre;
    }


    @Override
    public String getNombre(){
        return nombre;
    }
}
