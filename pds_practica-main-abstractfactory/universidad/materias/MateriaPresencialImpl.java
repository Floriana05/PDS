package universidad.materias;

public class MateriaPresencialImpl implements Materia{
    String nombre;
    public MateriaPresencialImpl(String nombre){
        this.nombre=nombre;
    }

    @Override
    public String getNombre(){
        return nombre;
    }
}
