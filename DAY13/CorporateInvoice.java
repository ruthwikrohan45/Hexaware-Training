
import java.util.*;

public class CorporateInvoice extends Invoice {

    String companyName;

    CorporateInvoice(String customerName, String companyName,
                     List<InvoiceLine> items) {

        super(customerName, items);
        this.companyName = companyName;
    }

    void printCorporateInvoice() {
        System.out.println("\n===== CORPORATE INVOICE =====");
        System.out.println("Company: " + companyName);
        System.out.println("Contact: " + customerName);
        System.out.println("Invoice No: " + invoiceNumber);
        System.out.println("Subtotal: ₹" + getSubtotal());
        System.out.println("Tax: ₹" + calculateTax());
        System.out.println("Grand Total: ₹" + getGrandTotal());
    }
}
