package universidad.factories;

import universidad.alumnos.Alumno;
import universidad.alumnos.AlumnoPresencialImpl;
import universidad.alumnos.AlumnoVirtualImpl;
import universidad.aulas.Aula;
import universidad.aulas.AulaPresencialImpl;
import universidad.aulas.AulavirtualImpl;
import universidad.cursos.Curso;
import universidad.cursos.Virtual;
import universidad.materias.Materia;
import universidad.materias.MateriaVirtualImpl;

public class FactoryVirtual implements Factory {

    @Override
    public Curso crearCurso(){
        return new Virtual();
    }
    @Override
    public Materia crearMateria(String unaMateria){
        return new MateriaVirtualImpl(unaMateria);
    }
    @Override
    public Aula crearAula(int unAula){
        return new AulavirtualImpl(unAula);

    }
    @Override
    public Alumno crearAlumno(String unAlumno){
        return new AlumnoVirtualImpl(unAlumno);

    }
    
}
