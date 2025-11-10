/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio2zoologico;

/**
 *
 * @author 57322
 */
public class Admin extends Persona {
    private String departamento;
    
    public Admin(String nombre, String id, int edad, String departamento) {
        super(nombre, id, edad);
        this.departamento = departamento;
    }
    
    public String gestionarZoologico() {
        return nombre + " esta gestionando el zoologico";
    }
    
    public String generarReporte() {
        return nombre + " esta generando un reporte del departamento de " + departamento;
    }
    
    public String contratarPersonal() {
        return nombre + " esta contratando nuevo personal";
    }
     public void mostrarFuncionalidades() {
        System.out.println("\n=== FUNCIONALIDADES DEL ADMINISTRADOR ===");
        System.out.println("Nombre: " + nombre);
        System.out.println("Cargo: Administrador");
        System.out.println("Departamento: " + departamento);
        System.out.println("\nFunciones principales:");
        System.out.println("1. Gestionar el zoologico");
        System.out.println("2. Generar reportes administrativos");
        System.out.println("3. Contratar y despedir personal");
        System.out.println("4. Supervisar operaciones generales");
        System.out.println("5. Aprobar presupuestos");
        System.out.println("6. Tomar decisiones estrategicas");
    }
    @Override
    public String toString() {
        return super.toString() + ", Departamento: " + departamento;
    }
}