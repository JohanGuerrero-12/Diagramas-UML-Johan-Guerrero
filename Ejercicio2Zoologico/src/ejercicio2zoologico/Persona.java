/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio2zoologico;

/**
 *
 * @author 57322
 */
public class Persona {
    protected String nombre;
    protected String id;
    protected int edad;
    
    public Persona(String nombre, String id, int edad) {
        this.nombre = nombre;
        this.id = id;
        this.edad = edad;
    }
    
    public String trabajar() {
        return nombre + " esta trabajando en el zoologico";
    }
    
    @Override
    public String toString() {
        return this.getClass().getSimpleName() + ": " + nombre + 
               " (ID: " + id + ", " + edad + " años)";
    }
}