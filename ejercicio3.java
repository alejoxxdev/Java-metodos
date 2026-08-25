public class ejercicio3 {

    public static double calcularAreaRectangulo(double base, double altura){
        return base * altura;
    }
    public static void main(String[] args) {
        double base = 5.0;
        double altura = 3.0;
        double area = calcularAreaRectangulo(base, altura);
        System.out.println("El área del rectángulo es: " + area);
    }
}
