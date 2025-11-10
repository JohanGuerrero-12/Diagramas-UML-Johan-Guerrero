/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio2zoologico;

/**
 *
 * @author 57322
 */
class Leon extends Mamifero {
    private double longitudMelena;
    
    public Leon(String nombre, int edad, double peso, double longitudMelena) {
        super(nombre, edad, peso, "corto y dorado");
        this.longitudMelena = longitudMelena;
    }
    
    @Override
    public String hacerSonido() {
        return nombre + " ruge: ROAAAAR";
    }
    
    public String cazar() {
        return nombre + " esta cazando en manada";
    }
    
    @Override
    public String toString() {
        return super.toString() + ", Melena: " + longitudMelena + " cm";
    }
}