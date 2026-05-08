package level1;

public class IntegralSolver {
    // Функція згідно з варіантом 9: x / (3 * (2 + 3x)^3)
    private static double f(double x) {
        return x / (3 * Math.pow(2 + 3 * x, 3));
    }

    public static void run(double a, double b, double h) {
        System.out.println("\n=== РІВЕНЬ 1: ЧИСЕЛЬНЕ ІНТЕГРУВАННЯ ===");
        int n = (int) Math.round((b - a) / h);

        // 1. Метод прямокутників (середніх)
        double sumRect = 0;
        for (int i = 0; i < n; i++) {
            sumRect += f(a + h * (i + 0.5));
        }
        double resRect = sumRect * h;

        // 2. Метод трапецій
        double sumTrap = (f(a) + f(b)) / 2.0;
        for (int i = 1; i < n; i++) {
            sumTrap += f(a + i * h);
        }
        double resTrap = sumTrap * h;

        // 3. Метод Сімпсона (парабол)
        double sumSimp = f(a) + f(b);
        for (int i = 1; i < n; i++) {
            double x = a + i * h;
            if (i % 2 != 0) {
                sumSimp += 4 * f(x);
            } else {
                sumSimp += 2 * f(x);
            }
        }
        double resSimp = (h / 3.0) * sumSimp;

        System.out.printf("Метод прямокутників: %.10f\n", resRect);
        System.out.printf("Метод трапецій:     %.10f\n", resTrap);
        System.out.printf("Метод Сімпсона:      %.10f\n", resSimp);
    }
}