/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio2zoologico;

/**
 *
 * @author 57322
 */
class Cocodrilo extends Reptil {
    private double longitudTotal;
    
    public Cocodrilo(String nombre, int edad, double peso, double longitudTotal) {
        super(nombre, edad, peso, "duras y rugosas");
        this.longitudTotal = longitudTotal;
    }
    
    @Override
    public String hacerSonido() {
        return nombre + " gruñe: GRRRRR";
    }
    
    public String nadar() {
        return nombre + " esta nadando en el agua";
    }
    
    @Override
    public String toString() {
        return super.toString() + ", Longitud: " + longitudTotal + " metros";
    }
}