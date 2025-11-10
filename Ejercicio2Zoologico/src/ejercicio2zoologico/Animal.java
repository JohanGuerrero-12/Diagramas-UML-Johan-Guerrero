/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio2zoologico;

/**
 *
 * @author 57322
 */
public class Animal {
    protected String nombre;
    protected int edad;
    protected double peso;
    
    public Animal(String nombre, int edad, double peso) {
        this.nombre = nombre;
        this.edad = edad;
        this.peso = peso;
    }
    
    public String comer() {
        return nombre + " esta comiendo";
    }
    
    public String dormir() {
        return nombre + " esta durmiendo";
    }
    
    public String hacerSonido() {
        return "Sonido generico de animal";
    }
    
    @Override
    public String toString() {
        return this.getClass().getSimpleName() + ": " + nombre + 
               ", " + edad + " años, " + peso + " kg";
    }
}