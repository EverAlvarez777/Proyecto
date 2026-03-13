package academico;

import academico.modelo.Estudiante;
import java.util.ArrayList;
import java.util.Scanner;

public class Academico {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<Estudiante> listaEstudiantes = new ArrayList();
        while (true) {
            System.out.print("\nMenu:\n"
                    + "1. Registrar nuevo estudiante\n"
                    + "2. Registar Materia\n"
                    + "3. Registrar Nota\n"
                    + "4. Listar Estudiantes\n"
                    + "5. Mostar promedio\n"
                    + "Digite una opcion (1-5): ");
            int opcion = sc.nextInt();
            sc.nextLine();
            switch (opcion) {
                case 1:
                    RegistarEstudiante(listaEstudiantes);
                    break;
                case 2:
                    RegistrarMateria(listaEstudiantes);
                    break;
                case 3:
                    RegistrarNota();
                    break;
                case 4:
                    listarEstudiantes(listaEstudiantes);
                    break;
                case 5:
                    MostrarPromedio();
                    break;
                default:
                    throw new AssertionError();
            }
            }
        }
    
    public static void RegistarEstudiante(ArrayList<Estudiante> listaEstudiantes) { 
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese el ID que tendra el nuevo estudiante: ");
        int id = sc.nextInt();
        sc.nextLine();
        System.out.print("Ingrese el nombre del nuevo estudiante: ");
        String nombre = sc.nextLine();
        System.out.print("Ingrese la direccion del estudiante: ");
        String direccion = sc.nextLine();
        System.out.print("Ingrese el telefono del estudiante: ");
        String telefono = sc.nextLine();
        Estudiante student = new Estudiante(id, nombre, direccion, telefono);
        listaEstudiantes.add(student);
        System.err.println("¡Estudiante Registrado con Exito!"); 
        System.out.print(student.toString());
    }
    public static void RegistrarMateria(ArrayList<Estudiante> listaEstudiantes){
        Scanner sc = new Scanner(System.in);
    System.out.print("Ingrese el ID del estudiante: ");
        int idIngresado = sc.nextInt();
        sc.nextLine();
        for (Estudiante e : listaEstudiantes) {
         if(e.id == idIngresado){
             
         }   
        }
    }
    public static void RegistrarNota() {  
    }
    public static void listarEstudiantes(ArrayList<Estudiante> listaEstudiantes) {
        for (Estudiante e : listaEstudiantes) {
            System.out.println("\n"+e.nombre);    
        }
    }
    public static void MostrarPromedio() {  
    }
}
