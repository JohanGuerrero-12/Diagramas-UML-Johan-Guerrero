/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio2zoologico;

/**
 *
 * @author 57322
 */
class Mamifero extends Animal {
    protected String tipoPelaje;
    
    public Mamifero(String nombre, int edad, double peso, String tipoPelaje) {
        super(nombre, edad, peso);
        this.tipoPelaje = tipoPelaje;
    }
    
    public String amamantar() {
        return nombre + " esta amamantando a sus crias";
    }
    
    @Override
    public String toString() {
        return super.toString() + ", Pelaje: " + tipoPelaje;
    }
}