public class ejercicio7 {public static double calcularPromedioClase(double[] calificaciones) {
    double suma = 0;
    for (double nota : calificaciones) {
        suma += nota;
    }
    return suma / calificaciones.length;
}

    public static void main(String[] args) {
        double[] grupo = {3.5, 4.0, 2.8, 5.0, 3.9};

        double promedioGeneral = calcularPromedioClase(grupo);

        System.out.println("El promedio general del grupo es: " + promedioGeneral);
    }

}
