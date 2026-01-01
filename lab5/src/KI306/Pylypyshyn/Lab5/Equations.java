package lab5.src.KI306.Pylypyshyn.Lab5;

/**
 * Performs calculation for variant 16:
 * y = 7x / tg(2x - 4)
 */
public class Equations {

    private double result;

    public void calculate(double x) {
        double rad = (2 * x - 4) * Math.PI / 180.0;
        double y = 7 * x / Math.tan(rad);
        result = y;
    }

    public double getResult() {
        return result;
    }
}