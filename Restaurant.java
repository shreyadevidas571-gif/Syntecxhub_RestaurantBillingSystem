import java.util.ArrayList;

public class Restaurant {

    ArrayList<MenuItem> orders = new ArrayList<>();

    public void addItem(MenuItem item) {
        orders.add(item);
    }

    public void removeItem(String name) {

        orders.removeIf(item ->
            item.name.equalsIgnoreCase(name));
    }

    public void printBill() {

        double subtotal = 0;

        System.out.println("\n----- BILL -----");

        for(MenuItem item : orders) {

            double total = item.total();

            subtotal += total;

            System.out.println(
                item.name + " x" +
                item.quantity +
                " = " + total
            );
        }

        double gst = subtotal * 0.05;

        double finalTotal = subtotal + gst;

        System.out.println("Subtotal: " + subtotal);
        System.out.println("GST: " + gst);
        System.out.println("Total: " + finalTotal);
    }
}