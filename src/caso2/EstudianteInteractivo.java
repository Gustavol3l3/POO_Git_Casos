package caso2;

import java.util.Scanner;


class Estudiante {
    private String nombre;
    private int edad;
    private String carrera;

   
    public Estudiante(String nombre, int edad, String carrera) {
        this.nombre = nombre;
        this.edad = edad;
        this.carrera = carrera;
    }

    
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public String getCarrera() {
        return carrera;
    }

    public void setCarrera(String carrera) {
        this.carrera = carrera;
    }

    
    public void mostrarDatos() {
        System.out.println("\n--- Datos del Estudiante ---");
        System.out.println("Nombre: " + nombre);
        System.out.println("Edad: " + edad);
        System.out.println("Carrera: " + carrera);
    }
}


public class EstudianteInteractivo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese el nombre del estudiante: ");
        String nombre = sc.nextLine();

        System.out.print("Ingrese la edad del estudiante: ");
        int edad = sc.nextInt();
        sc.nextLine(); 

        System.out.print("Ingrese la carrera del estudiante: ");
        String carrera = sc.nextLine();

        
        Estudiante estudiante = new Estudiante(nombre, edad, carrera);

       
        estudiante.mostrarDatos();

        sc.close();
    }
}
