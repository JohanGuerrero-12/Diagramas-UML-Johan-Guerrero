/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio2zoologico;

/**
 *
 * @author 57322
 */
public class Cuidador extends Persona {
    private String areaAsignada;
    
    public Cuidador(String nombre, String id, int edad, String areaAsignada) {
        super(nombre, id, edad);
        this.areaAsignada = areaAsignada;
    }
    
    public String alimentarAnimal(Animal animal) {
        return nombre + " esta alimentando a " + animal.nombre;
    }
    
    public String limpiarHabitat() {
        return nombre + " esta limpiando el area de " + areaAsignada;
    }
    
    public String revisarSalud(Animal animal) {
        return nombre + " esta revisando la salud de " + animal.nombre;
    }
    public void mostrarFuncionalidades() {
        System.out.println("\n=== FUNCIONALIDADES DEL CUIDADOR ===");
        System.out.println("Nombre: " + nombre);
        System.out.println("Cargo: Cuidador de Animales");
        System.out.println("Area Asignada: " + areaAsignada);
        System.out.println("\nFunciones principales:");
        System.out.println("1. Alimentar a los animales");
        System.out.println("2. Limpiar y mantener los habitats");
        System.out.println("3. Revisar el estado de salud de los animales");
        System.out.println("4. Observar comportamiento animal");
        System.out.println("5. Administrar medicamentos");
        System.out.println("6. Enriquecer el ambiente de los animales");
        System.out.println("7. Reportar cualquier anomalia");
    }
    
    @Override
    public String toString() {
        return super.toString() + ", Area: " + areaAsignada;
    }
}