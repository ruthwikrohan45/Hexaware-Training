
public class InvoiceLine {
    String itemName;
    int quantity;
    double price;

    InvoiceLine(String itemName, int quantity, double price) {
        this.itemName = itemName;
        this.quantity = quantity;
        this.price = price;
    }

    double getTotal() {
        return quantity * price;
    }

    @Override
    public String toString() {
        return itemName + " | Quantity: " + quantity +
               " | Price: " + price +
               " | Total: " + getTotal();
    }
}
