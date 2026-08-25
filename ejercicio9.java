public class ejercicio9 {
    public static String clasificarNota(double nota) {
        if (nota < 3.0) {
            return "Reprobado";
        } else if (nota >= 3.0 && nota < 4.5) {
            return "Aprobado";
        } else {
            return "Excelente";
        }
    }

    public static void main(String[] args) {
        double n1 = 2.8;
        double n2 = 3.5;
        double n3 = 4.7;

        System.out.println("Nota " + n1 + ": " + clasificarNota(n1));
        System.out.println("Nota " + n2 + ": " + clasificarNota(n2));
        System.out.println("Nota " + n3 + ": " + clasificarNota(n3));
    }
}
