public class ejercicio8 {

        public static int[] generarTablaMultiplicar(int numero) {
        int[] tabla = new int[10];
        for (int i = 0; i < 10; i++) {
            tabla[i] = numero * (i + 1);
        }
        return tabla;
    }
        public static void main(String[] args) {
        int numero = 7;
        int[] resultados = generarTablaMultiplicar(numero);

        System.out.println("Tabla de multiplicar del " + numero + ":");
        for (int i = 0; i < resultados.length; i++) {
            System.out.println(numero + " x " + (i + 1) + " = " + resultados[i]);
        }
    }
}
