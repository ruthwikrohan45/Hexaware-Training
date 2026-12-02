
import java.util.*;

public class Invoice {

    static int counter;

    int invoiceNumber;
    String customerName;
    List<InvoiceLine> items;

    static {
        counter = 1000;
        System.out.println("Invoice System Initialized");
    }

    Invoice(String customerName, List<InvoiceLine> items) {
        this.invoiceNumber = ++counter;
        this.customerName = customerName;
        this.items = new ArrayList<>(items);
    }

    double getSubtotal() {
        double total = 0;

        for (InvoiceLine item : items) {
            total += item.getTotal();
        }

        return total;
    }

    final double calculateTax() {
        return getSubtotal() * TaxConfig.TAX_RATE;
    }

    double getGrandTotal() {
        return getSubtotal() + calculateTax();
    }

    @Override
    public String toString() {
        return "Invoice Number: " + invoiceNumber +
               "\nCustomer: " + customerName +
               "\nItems: " + items +
               "\nSubtotal: " + getSubtotal() +
               "\nTax: " + calculateTax() +
               "\nGrand Total: " + getGrandTotal();
    }
}
