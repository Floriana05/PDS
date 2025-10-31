package universidad.factories;

import universidad.alumnos.Alumno;
import universidad.alumnos.AlumnoPresencialImpl;
import universidad.aulas.Aula;
import universidad.aulas.AulaPresencialImpl;
import universidad.cursos.Curso;
import universidad.cursos.Presencial;
import universidad.materias.Materia;
import universidad.materias.MateriaPresencialImpl;

public class FactoryPresencial implements Factory {
    @Override
    public Curso crearCurso(){
        return new Presencial();
    }
    @Override
    public Materia crearMateria(String unaMateria){
        return new MateriaPresencialImpl(unaMateria);
   }
    @Override
    public Aula crearAula(int unAula){
        return new AulaPresencialImpl(unAula);

    }
    @Override
    public Alumno crearAlumno(String unAlumno){
        return new AlumnoPresencialImpl(unAlumno);

    }
    
}
