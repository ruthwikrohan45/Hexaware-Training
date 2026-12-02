
import java.util.*;

public class RetailInvoice extends Invoice {

    RetailInvoice(String customerName, List<InvoiceLine> items) {
        super(customerName, items);
    }

    void printRetailInvoice() {
        System.out.println("\n===== RETAIL INVOICE =====");
        System.out.println("Customer: " + customerName);
        System.out.println("Invoice No: " + invoiceNumber);
        System.out.println("Total Amount: ₹" + getGrandTotal());
        System.out.println("Thank you for shopping!");
    }
}
