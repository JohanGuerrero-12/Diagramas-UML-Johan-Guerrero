/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio2zoologico;

/**
 *
 * @author 57322
 */
class Elefante extends Mamifero {
    private double longitudTrompa;
    
    public Elefante(String nombre, int edad, double peso, double longitudTrompa) {
        super(nombre, edad, peso, "grueso y gris");
        this.longitudTrompa = longitudTrompa;
    }
    
    @Override
    public String hacerSonido() {
        return nombre + " barrita: PRRRRRR";
    }
    
    public String usarTrompa() {
        return nombre + " esta usando su trompa de " + longitudTrompa + " cm";
    }
    
    @Override
    public String toString() {
        return super.toString() + ", Trompa: " + longitudTrompa + " cm";
    }
}