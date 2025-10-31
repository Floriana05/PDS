package universidad.alumnos;

public class AlumnoVirtualImpl implements Alumno {
    String nombre;
    public AlumnoVirtualImpl(String nombre){
        this.nombre=nombre;
    }


    @Override
    public String getNombre(){
        return nombre;
    }
    
}
