public class Calculadora {

    public static int suma(int a, int b) {
        return a + b;
    }

HEAD
 HEAD
feature-multiplicar
    public static int multiplica(int a, int b) {
        return a * b;
    }

    public static void main(String[] args) {
        System.out.println("Resultado suma: " + sumar(8, 78));
        System.out.println("Resultado multiplicación: " + multiplica(15, 4));
HEAD

    public static int resta(int a, int b) {
        return a - b;
    }

    public static void main(String[] args) {
        System.out.println("Resultado suma: " + suma(12, 78));
        System.out.println("Resultado resta: " + resta(17, 8));
 feature-resta
 feature-multiplicar
    }
}
