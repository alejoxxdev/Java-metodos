public class ejercicio2 {

    public static void saludarEstudiante (String nombre, int edad){
        System.out.println("¡Hola " + nombre + "! Tienes " + edad + " años. Bienvenido al Instituto.");
    }
    public static void main(String[] args) {
        saludarEstudiante("Alejandro", 18);
        saludarEstudiante("Brandon", 10);
    }
}
