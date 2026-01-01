package lab6.src.KI306.Pylypyshyn.Lab6;

/**
 * Interface for land plot items
 */
public interface PlotItem extends Comparable<PlotItem> {
    double getArea(); // returns area of the object

    void print(); // prints info
}
