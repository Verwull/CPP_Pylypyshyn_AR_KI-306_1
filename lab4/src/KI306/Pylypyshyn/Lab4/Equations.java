package lab4.src.KI306.Pylypyshyn.Lab4;

/**
 * Class that computes y = 7x / tg(2x - 4)
 */
public class Equations
{
    /**
     * Calculates expression 7x / tg(2x - 4) for given x
     * @param x angle in degrees
     * @return y result
     * @throws CalcException if impossible to compute
     */
    public double calculate(int x) throws CalcException
    {
        double y, rad;

        // переводимо в радіани
        rad = (2 * x - 4) * Math.PI / 180.0;

        try {
            y = (7.0 * x) / Math.tan(rad);

            // перевірка на некоректний результат
            if (Double.isNaN(y) || Double.isInfinite(y))
                throw new ArithmeticException();

        } catch (ArithmeticException ex) {

            if (Math.tan(rad) == 0)
                throw new CalcException("Error: tangent is zero → division impossible");

            if (x == 0)
                throw new CalcException("Error: x = 0, expression degenerates");

            throw new CalcException("Unknown calculation error");
        }

        return y;
    }
}
