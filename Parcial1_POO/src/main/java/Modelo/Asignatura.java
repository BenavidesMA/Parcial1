/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author Miguel
 */
public class Asignatura {

    String nombre;

    public Asignatura(String nombre) {
        this.nombre = nombre;
    }

    public String materiaDes() {
        nombre = "Ingreses la nota de Desarrollo: ";
        return nombre;
    }

    public String materiaMat() {
        nombre = "Ingrese la nota de Matemáticas: ";
        return nombre;
    }

}
