
import java.util.*;

public class Main {

    public static void main(String[] args) {

        List<InvoiceLine> items = new ArrayList<>();

        items.add(new InvoiceLine("Laptop", 2, 45000));
        items.add(new InvoiceLine("Mouse", 3, 500));
        items.add(new InvoiceLine("Keyboard", 1, 1200));

        // TASK 2 - String.format and Text Block

        System.out.println("===== TASK 2: FORMATTED INVOICE =====");

        String heading = """
                ==============================================
                         ABC COMPANY - INVOICE
                ==============================================
                """;

        System.out.println(heading);

        String table = String.format("%-15s %8s %12s %12s",
                "Item", "Quantity", "Price", "Total");

        System.out.println(table);

        for (InvoiceLine item : items) {

            String row = String.format("%-15s %8d %12s %12s",
                    item.itemName,
                    item.quantity,
                    "₹" + item.price,
                    "₹" + item.getTotal());

            System.out.println(row);
        }

        // TASK 3 - toString and Logging

        Invoice invoice = new Invoice("Rahul", items);

        System.out.println("\n===== TASK 3: TOSTRING =====");

        System.out.println(invoice);

        for (InvoiceLine item : items) {
            System.out.println(item);
        }

        System.out.println("\nLOG: Invoice generated successfully: " + invoice);


        // TASK 4 - Static and Final

        System.out.println("\n===== TASK 4: STATIC AND FINAL =====");

        Invoice invoice2 = new Invoice("Ajay", items);

        System.out.println("Invoice 1 Number: " + invoice.invoiceNumber);
        System.out.println("Invoice 2 Number: " + invoice2.invoiceNumber);

        System.out.println("Invoice Counter: " + Invoice.counter);

        System.out.println("Final Tax Rate: " +
                (TaxConfig.TAX_RATE * 100) + "%");

        System.out.println("Tax Amount: ₹" + invoice.calculateTax());


        // TASK 5 - instanceof Pattern Matching

        System.out.println("\n===== TASK 5: INSTANCEOF =====");

        RetailInvoice retail =
                new RetailInvoice("Ravi", items);

        CorporateInvoice corporate =
                new CorporateInvoice("Arun", "ABC Technologies", items);

        List<Invoice> invoices = Arrays.asList(retail, corporate);

        for (Invoice inv : invoices) {

            if (inv instanceof RetailInvoice r) {
                r.printRetailInvoice();
            }

            else if (inv instanceof CorporateInvoice c) {
                c.printCorporateInvoice();
            }
        }
    }
}
