package lab6.src.KI306.Pylypyshyn.Lab6;

/**
 * Driver for Lab 6, variant 16
 */
public class LandPlotApp {

    public static void main(String[] args) {

        LandPlot<PlotItem> plot = new LandPlot<>();

        plot.addItem(new House("Cottage", 120.5));
        plot.addItem(new Garden("Apple trees", 80.0));
        plot.addItem(new Garden("Vegetable garden", 45.2));
        plot.addItem(new House("Guest house", 60.0));

        plot.printAll();

        PlotItem max = plot.findMax();
        System.out.println("\nLargest object on land plot:");
        max.print();
    }
}
