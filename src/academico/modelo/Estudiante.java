/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package academico.modelo;
import java.util.ArrayList;
/**
 *
 * @author UIS
 */
public class Estudiante {
public int id;
public String nombre;
String direccion;
String telefono;
ArrayList<Materias> materias;
    public Estudiante(int id, String nombre, String direccion, String telefono) {
        this.id = id;
        this.nombre = nombre;
        this.direccion = direccion;
        this.telefono = telefono;
        materias= new ArrayList<>();
    }

    @Override
    public String toString() {
        return "Estudiante{" + "id=" + id + ", nombre=" + nombre + ", direccion=" + direccion + ", telefono=" + telefono + ", materias=" + materias + '}';
    }

}
