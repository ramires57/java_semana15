
public class Ejercicio1 {
    public static void main(String[] args) {
        contar1aN(5);
    }

    static void contar1aN(int n) {
        if (n > 0) {
            contar1aN(n - 1);
            System.out.print(n + " ");
        }
    }
}
