import java.util.Scanner;
import level1.IntegralSolver;
import level2.EquationSolver;
import level3.DifferentialSolver;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Рівень 1
        IntegralSolver.run(3.0, 5.0, 0.2);

        // Рівень 2 (інтервал обираємо [0.5, 1.0], точність 0.0001)
        EquationSolver.run(0.5, 1.0, 0.0001);

        // Рівень 3 (дані з клавіатури за методичкою)
        System.out.println("\nВведіть дані для завдання 3 рівня:");
        System.out.print("Початкове x0 (напр. 1): ");
        double x0 = sc.nextDouble();
        System.out.print("Початкове y0 (напр. 2): ");
        double y0 = sc.nextDouble();
        System.out.print("Кінцеве xEnd (напр. 2): ");
        double xEnd = sc.nextDouble();
        System.out.print("Крок h (напр. 0.1): ");
        double h = sc.nextDouble();

        DifferentialSolver.run(x0, y0, xEnd, h);

        sc.close();
    }
}