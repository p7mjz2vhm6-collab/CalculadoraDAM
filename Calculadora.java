public class Calculadora {

    public static int suma(int a, int b) {
        return a + b;
    }

    public static int resta(int a, int b) {
        return a - b;
    }

    public static void main(String[] args) {
        System.out.println("Resultado suma: " + suma(12, 78));
        System.out.println("Resultado resta: " + resta(17, 8));
    }
}
