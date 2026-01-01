package lab6.src.KI306.Pylypyshyn.Lab6;

/**
 * Garden object for land plot
 */
public class Garden implements PlotItem {
    private String type;
    private double area;

    public Garden(String type, double area) {
        this.type = type;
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
        System.out.println("Garden: " + type + ", area = " + area + " m²");
    }
}
