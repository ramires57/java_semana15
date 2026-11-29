public class Ejercicio3 {
    public static void main(String[] args) {
        System.out.println("Suma: " + sumar(10));
    }

    static int sumar(int n) {
        if (n <= 1) return n;
        return n + sumar(n - 1);
    }
}
