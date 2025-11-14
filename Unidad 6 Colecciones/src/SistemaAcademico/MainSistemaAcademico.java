/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package SistemaAcademico;

/**
 *
 * @author rinal
 */
public class MainSistemaAcademico {
    
   public static void main(String[] args) {
        Universidad uni = new Universidad("UTN");

        // Crear profesores
        Profesor p1 = new Profesor("P1", "Ana López", "Matemática");
        Profesor p2 = new Profesor("P2", "Carlos Pérez", "Programación");
        Profesor p3 = new Profesor("P3", "María Gómez", "Bases de Datos");

        // Crear cursos
        Curso c1 = new Curso("C101", "Álgebra");
        Curso c2 = new Curso("C102", "Java Básico");
        Curso c3 = new Curso("C103", "SQL Avanzado");
        Curso c4 = new Curso("C104", "Estadística");
        Curso c5 = new Curso("C105", "Programación Web");

        // Agregar profesores y cursos
        uni.agregarProfesor(p1);
        uni.agregarProfesor(p2);
        uni.agregarProfesor(p3);

        uni.agregarCurso(c1);
        uni.agregarCurso(c2);
        uni.agregarCurso(c3);
        uni.agregarCurso(c4);
        uni.agregarCurso(c5);

        // Asignar profesores a cursos
        uni.asignarProfesorACurso("C101", "P1");
        uni.asignarProfesorACurso("C102", "P2");
        uni.asignarProfesorACurso("C103", "P3");
        uni.asignarProfesorACurso("C104", "P1");
        uni.asignarProfesorACurso("C105", "P2");

        System.out.println("\n📚 Cursos con sus profesores:");
        uni.listarCursos();

        System.out.println("\n👩‍🏫 Profesores con sus cursos:");
        uni.listarProfesores();

        // Cambiar profesor de un curso
        System.out.println("\n🔄 Cambiar profesor de C105 a P3:");
        uni.asignarProfesorACurso("C105", "P3");
        uni.listarCursos();
        uni.listarProfesores();

        // Remover un curso
        System.out.println("\n🗑️ Eliminar curso C102:");
        uni.eliminarCurso("C102");
        uni.listarCursos();
        uni.listarProfesores();

        // Remover un profesor
        System.out.println("\n🗑️ Eliminar profesor P1:");
        uni.eliminarProfesor("P1");
        uni.listarCursos();
        uni.listarProfesores();

        // Reporte
        System.out.println("\n📊 Reporte de cursos por profesor:");
        uni.reporteCursosPorProfesor();
    }
}
