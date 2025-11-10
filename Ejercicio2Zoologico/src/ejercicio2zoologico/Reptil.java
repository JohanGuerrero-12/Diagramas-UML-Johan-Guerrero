/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio2zoologico;

/**
 *
 * @author 57322
 */
class Reptil extends Animal {
    protected String tipoEscamas;
    
    public Reptil(String nombre, int edad, double peso, String tipoEscamas) {
        super(nombre, edad, peso);
        this.tipoEscamas = tipoEscamas;
    }
    
    public String tomarSol() {
        return nombre + " esta tomando el sol para regular su temperatura";
    }
    
    @Override
    public String toString() {
        return super.toString() + ", Escamas: " + tipoEscamas;
    }
}