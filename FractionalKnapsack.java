import java.util.Arrays;
import java.util.Comparator;

class Item {
    double value, weight;

    // Constructor
    Item(double value, double weight) {
        this.value = value;
        this.weight = weight;
    }
}

public class FractionalKnapsack {

    // Function to calculate maximum value in the knapsack
    public static double getMaxValue(Item[] items, double capacity) {

        // Sort items by value-to-weight ratio (descending order)
        Arrays.sort(items, new Comparator<Item>() {
            @Override
            public int compare(Item a, Item b) {
                double r1 = a.value / a.weight;
                double r2 = b.value / b.weight;
                return Double.compare(r2, r1); // Sort in descending order
            }
        });

        double totalValue = 0.0; 
        double remainingCapacity = capacity;

        for (Item item : items) {

            if (item.weight <= remainingCapacity) {
                // Take full item
                totalValue += item.value;
                remainingCapacity -= item.weight;
            } else {
                // Take fractional part
                totalValue += item.value * (remainingCapacity / item.weight);
                break; 
            }
        }

        return totalValue;
    }

    // Driver code
    public static void main(String[] args) {

        Item[] items = {
            new Item(60, 10),
            new Item(100, 20),
            new Item(120, 30)
        };

        double capacity = 50;

        double maxValue = getMaxValue(items, capacity);

        System.out.println("Maximum value in Knapsack = " + maxValue);
    }
}
