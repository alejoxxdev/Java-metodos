public class ejercicio5 {

    // Versión 1: dos notas individuales
    public static double calcularPromedio(double nota1, double nota2) {
        return (nota1 + nota2) / 2;
    }

    // Versión 2: arreglo de notas
    public static double calcularPromedio(double[] notas) {
        double suma = 0;
        for (double nota : notas) {
            suma += nota;
        }
        return suma / notas.length;
    }

    // Metodo rpincipal
    public static void main(String[] args) {
        // Usando la versión con dos notas
        double promedioDosNotas = calcularPromedio(4.5, 3.8);
        System.out.println("Promedio de dos notas: " + promedioDosNotas);

        // Version Arreglo
        double[] notas = {3.5, 4.0, 2.8, 5.0};
        double promedioArreglo = calcularPromedio(notas);
        System.out.println("Promedio de arreglo de notas: " + promedioArreglo);
    }
}
