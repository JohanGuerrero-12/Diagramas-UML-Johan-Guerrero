/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejercicio2zoologico;

/**
 *
 * @author 57322
 */
public class Main {

    public static void main(String[] args) {
        System.out.println("///////////////////////////////////////////////");
        System.out.println("SISTEMA DE REGISTRO DE ANIMALES DEL ZOOLOGICO");
        System.out.println("///////////////////////////////////////////////");
        
        // Crear instancias de animales
        Leon leon = new Leon("Simba", 5, 190, 25);
        Elefante elefante = new Elefante("Dumbo", 12, 5400, 180);
        Cocodrilo cocodrilo = new Cocodrilo("Gustavo", 15, 450, 4.5);
        Iguana iguana = new Iguana("Verde", 3, 2.5, "verde brillante");
        
        // Crear instancias de personal
        Admin admin = new Admin("Ismerai Suarez", "A001", 25, "Administracion General");
        Cuidador cuidador1 = new Cuidador("Ana Mejia", "C001", 40, "Mamíferos");
        Cuidador cuidador2 = new Cuidador("Rodolfo Guerrero", "C002", 42, "Reptiles");
        
        // Array de todos los animales
        Animal[] animales = {leon, elefante, cocodrilo, iguana};
        
        // Mostrar información del personal
        System.out.println("\n- PERSONAL DEL ZOOLOGICO -");
        
        // Mostrar funcionalidades del Admin
        admin.mostrarFuncionalidades();
        System.out.println("\nActividades actuales:");
        System.out.println(" * " + admin.trabajar());
        System.out.println(" * " + admin.gestionarZoologico());
        System.out.println(" * " + admin.generarReporte());
        System.out.println(" * " + admin.contratarPersonal());
        
        // Mostrar funcionalidades del Cuidador 1
        cuidador1.mostrarFuncionalidades();
        System.out.println("\nActividades actuales:");
        System.out.println(" * " + cuidador1.trabajar());
        System.out.println(" * " + cuidador1.limpiarHabitat());
        System.out.println(" * " + cuidador1.alimentarAnimal(leon));
        System.out.println(" * " + cuidador1.revisarSalud(elefante));
        
        // Mostrar funcionalidades del Cuidador 2
        cuidador2.mostrarFuncionalidades();
        System.out.println("\nActividades actuales:");
        System.out.println(" * " + cuidador2.trabajar());
        System.out.println(" * " + cuidador2.limpiarHabitat());
        System.out.println(" * " + cuidador2.alimentarAnimal(cocodrilo));
        System.out.println(" * " + cuidador2.revisarSalud(iguana));
        
        System.out.println("\n- REGISTRO DE ANIMALES -");
        for (int i = 0; i < animales.length; i++) {
            Animal animal = animales[i];
            System.out.println("\n" + animal);
            System.out.println(" * " + animal.hacerSonido());
            System.out.println(" * " + animal.comer());
            
            // Métodos específicos de cada tipo
            if (animal instanceof Mamifero) {
                System.out.println(" * " + ((Mamifero) animal).amamantar());
            } else if (animal instanceof Reptil) {
                System.out.println(" * " + ((Reptil) animal).tomarSol());
            }
            
            // Métodos únicos de cada especie
            if (animal instanceof Leon) {
                System.out.println(" * " + ((Leon) animal).cazar());
            } else if (animal instanceof Elefante) {
                System.out.println(" * " + ((Elefante) animal).usarTrompa());
            } else if (animal instanceof Cocodrilo) {
                System.out.println(" * " + ((Cocodrilo) animal).nadar());
            } else if (animal instanceof Iguana) {
                System.out.println(" * " + ((Iguana) animal).cambiarColor());
            }
        }
        
        System.out.println("\n//////////////////");
        System.out.println("Fin del registro");
        System.out.println("//////////////////");
    }
}
