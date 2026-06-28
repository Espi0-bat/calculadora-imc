public class CalculadoraRecursiva {

    // calcula base^exp sem usar Math.pow()
    // caso base: qualquer numero elevado a 0 e 1
    public static double potencia(double base, int exp) {
        if (exp == 0) return 1;
        return base * potencia(base, exp - 1);
    }

    public static double arredondar(double valor, int casas) {
        double fator = potencia(10, casas);
        return Math.round(valor * fator) / fator;
    }

    public static void separador() {
        System.out.println("=".repeat(52));
    }
}
