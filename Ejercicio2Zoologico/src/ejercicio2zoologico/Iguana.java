/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio2zoologico;

/**
 *
 * @author 57322
 */
class Iguana extends Reptil {
    private String color;
    
    public Iguana(String nombre, int edad, double peso, String color) {
        super(nombre, edad, peso, "pequeñas y superpuestas");
        this.color = color;
    }
    
    @Override
    public String hacerSonido() {
        return nombre + " hace un sonido suave: ssss...";
    }
    
    public String cambiarColor() {
        return nombre + " esta cambiando ligeramente su color " + color;
    }
    
    @Override
    public String toString() {
        return super.toString() + ", Color: " + color;
    }
}