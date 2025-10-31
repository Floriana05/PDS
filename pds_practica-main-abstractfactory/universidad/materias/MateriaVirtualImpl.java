package universidad.materias;

public class MateriaVirtualImpl implements Materia{
    String nombre;
    public MateriaVirtualImpl(String nombre){
        this.nombre=nombre;
    }

    @Override
    public String getNombre(){
        return nombre;
    }
    
}
