package lab6.src.KI306.Pylypyshyn.Lab6;

/**
 * House object for land plot
 */
public class House implements PlotItem {
    private String name;
    private double area;

    public House(String name, double area) {
        this.name = name;
        this.area = area;
    }

    public double getArea() {
        return area;
    }

    @Override
    public int compareTo(PlotItem o) {
        return Double.compare(this.area, o.getArea());
    }

    @Override
    public void print() {
        System.out.println("House: " + name + ", area = " + area + " m²");
    }
}
