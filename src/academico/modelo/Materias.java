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
public class Materias {
int id;
String nombre;
int creditos;
ArrayList<Float> notas;

    public Materias(int id, String nombre, int creditos) {
        this.id = id;
        this.nombre = nombre;
        this.creditos = creditos;
    }

    @Override
    public String toString() {
        return "Materias{" + "id=" + id + ", nombre=" + nombre + ", creditos=" + creditos + ", notas=" + notas + '}';
    }

}
