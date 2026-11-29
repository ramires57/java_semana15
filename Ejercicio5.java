public class Ejercicio5 {
    public static void main(String[] args) {
        System.out.println("Potencia: " + potencia(2, 3));
    }

    static int potencia(int base, int exp) {
        if (exp == 0) return 1;
        return base * potencia(base, exp - 1);
    }
}
