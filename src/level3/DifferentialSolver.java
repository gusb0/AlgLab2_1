package level3;

public class DifferentialSolver {
    // f(x, y) = (e^x - y) / x
    private static double f(double x, double y) {
        if (x == 0) return 0;
        return (Math.exp(x) - y) / x;
    }

    public static void run(double x0, double y0, double xEnd, double h) {
        System.out.println("\n=== РІВЕНЬ 3: ЧИСЛОВЕ РОЗВ'ЯЗАННЯ ДИФ. РІВНЯННЯ ===");
        System.out.printf("%-10s | %-10s\n", "x", "y");
        System.out.println("---------------------------");

        double x = x0;
        double y = y0;

        while (x <= xEnd + h / 10) {
            System.out.printf("%-10.2f | %-10.6f\n", x, y);

            // Рунге-Кутта 2-го порядку (метод модифікованого Ейлера)
            double k1 = h * f(x, y);
            double k2 = h * f(x + h, y + k1);

            y = y + 0.5 * (k1 + k2);
            x += h;
        }
    }
}