package lab6.src.KI306.Pylypyshyn.Lab6;

import java.util.ArrayList;

/**
 * Generic container for land plot objects
 */
public class LandPlot<T extends PlotItem> {

    private ArrayList<T> items;

    public LandPlot() {
        items = new ArrayList<>();
    }

    public void addItem(T item) {
        items.add(item);
        System.out.print("Added: ");
        item.print();
    }

    public void remove(int index) {
        if (index >= 0 && index < items.size()) {
            items.remove(index);
        }
    }

    public T getItem(int index) {
        return items.get(index);
    }

    public T findMax() {
        if (items.isEmpty())
            return null;

        T max = items.get(0);
        for (int i = 1; i < items.size(); i++) {
            if (items.get(i).compareTo(max) > 0)
                max = items.get(i);
        }
        return max;
    }

    public void printAll() {
        System.out.println("=== Land plot items ===");
        for (T item : items) {
            item.print();
        }
    }
}
