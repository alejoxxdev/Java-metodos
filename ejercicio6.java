public class ejercicio6 {
    public static class Estudiante {
        // Atributo de instancia
        private double nota;

        // Constructor
        public Estudiante(double nota) {
            this.nota = nota;
        }

        // Metodo de instancia depende del objeto
        public void mostrarBoletin() {
            System.out.println("La nota del estudiante es: " + this.nota);
        }

        // Metodo estatico no depende de ningún objeto
        public static void compararNotas(double n1, double n2) {
            if (n1 > n2) {
                System.out.println("La primera nota (" + n1 + ") es mayor que la segunda (" + n2 + ")");
            } else if (n1 < n2) {
                System.out.println("La segunda nota (" + n2 + ") es mayor que la primera (" + n1 + ")");
            } else {
                System.out.println("Ambas notas son iguales: " + n1);
            }
        }

        // Metodo principal
        public static void main(String[] args) {
            // Crear un estudiante y mostrar su boletin
            Estudiante e1 = new Estudiante(4.2);
            e1.mostrarBoletin();

            // Metodo estatico
            Estudiante.compararNotas(3.5, 4.0);
        }
    }

    //mostrarBoletin():
    //Depende del atributo nota de cada objeto, por eso debe ser de instancia, porque cada estudiante tiene su propia nota y el metodo necesita acceder a ese valor particular mediante this.nota

    //compararNotas(double n1, double n2):
    //Este metodo no depende de ningun objeto ni de atributos internos de la clase, solo recibe dos valores como parametros y los compara, al ser independiente de los objetos, se declara static para poder llamarlo directamente desde la clase sin necesidad de crear instancias


}
