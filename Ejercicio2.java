public class Ejercicio2 {
    public static void main(String[] args) {
        contarNa1(5);
    }

    static void contarNa1(int n) {
        if (n > 0) {
            System.out.print(n + " ");
            contarNa1(n - 1);
        }
    }
}
