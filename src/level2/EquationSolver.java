package level2;

public class EquationSolver {
    // Функція згідно з варіантом 9
    private static double f(double x) {
        return 2 * x * Math.exp(x) - 5;
    }

    // Похідна для методу дотичних: f'(x) = 2e^x + 2xe^x
    private static double df(double x) {
        return 2 * Math.exp(x) * (1 + x);
    }

    public static void run(double a, double b, double eps) {
        System.out.println("\n=== РІВЕНЬ 2: КОРЕНІ АЛГЕБРИЧНОГО РІВНЯННЯ ===");

        // 1. Метод половинчастого ділення
        double st = a, en = b, mid = a;
        while ((en - st) > eps) {
            mid = (st + en) / 2;
            if (f(st) * f(mid) < 0) en = mid;
            else st = mid;
        }
        System.out.printf("Метод півділення: %.6f\n", mid);

        // 2. Метод дотичних (Ньютона)
        double xNext = b; // Початкове наближення
        for (int i = 0; i < 100; i++) {
            double xPrev = xNext;
            xNext = xPrev - f(xPrev) / df(xPrev);
            if (Math.abs(xNext - xPrev) < eps) break;
        }
        System.out.printf("Метод дотичних:   %.6f\n", xNext);

        // 3. Метод хорд
        double x0 = a, x1 = b, xH = 0;
        for (int i = 0; i < 100; i++) {
            xH = x1 - f(x1) * (x1 - x0) / (f(x1) - f(x0));
            if (Math.abs(xH - x1) < eps) break;
            x1 = xH;
        }
        System.out.printf("Метод хорд:       %.6f\n", xH);
    }
}