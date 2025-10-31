package universidad;

import universidad.factories.FactoryPresencial;
import universidad.factories.FactoryVirtual;
import universidad.factories.Factory;
import universidad.alumnos.Alumno;
import universidad.cursos.Curso;


public class Main {

    public static void main(String[] args) {

        Factory factoryPresencial = new FactoryPresencial();
        Factory factoryVirtual = new FactoryVirtual();



        Curso cursoPresencial = factoryPresencial.crearCurso();
        cursoPresencial.asignarMateria(factoryPresencial.crearMateria("Materia Pedro"));
        cursoPresencial.agregarAlumno(factoryPresencial.crearAlumno("Pedro"));
        cursoPresencial.agregarAlumno(factoryPresencial.crearAlumno("Andre"));
        for (Alumno alumno: cursoPresencial.alumnos()){
            System.out.println(alumno.getNombre()+ "");
        }
        System.out.println();
        cursoPresencial.asignarAula(factoryPresencial.crearAula(111));

        Curso cursoVirtual = factoryVirtual.crearCurso();
        cursoVirtual.asignarMateria(factoryVirtual.crearMateria("Materia Juan"));
        cursoVirtual.agregarAlumno(factoryVirtual.crearAlumno("Juan"));
        cursoVirtual.agregarAlumno(factoryVirtual.crearAlumno("Caca"));
        
        cursoVirtual.asignarAula(factoryVirtual.crearAula(1234));

        System.out.println(cursoPresencial.materia().getNombre());
        for (Alumno alumno: cursoPresencial.alumnos()){
            System.out.println(alumno.getNombre()+ "");
        }
        System.out.println(cursoPresencial.aulaAsignada().getNumero());
        
        System.out.println();
        System.out.println(cursoVirtual.materia().getNombre());
        for (Alumno alumno: cursoVirtual.alumnos()){
            System.out.println(alumno.getNombre()+ "");
        }
        System.out.println(cursoVirtual.aulaAsignada().getNumero());






    }

}

