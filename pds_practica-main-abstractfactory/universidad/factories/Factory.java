package universidad.factories;
import universidad.alumnos.Alumno;
import universidad.cursos.Curso;
import universidad.materias.Materia;
import universidad.aulas.Aula;


public interface Factory {


    Materia crearMateria(String nombreMateria);
    Aula crearAula(int idAula);
    Alumno crearAlumno(String nombreAlumno);
    Curso crearCurso();
}