public class ejercicio4 {

    public static boolean esPar(int numero) {
        return numero % 2 == 0;
    }

    public static void main(String[] args) {
        int n1 = 10;
        int n2 = 7;
        System.out.println("¿" + n1 + " es par? " + esPar(n1));
        System.out.println("¿" + n2 + " es par? " + esPar(n2));
    }
}
