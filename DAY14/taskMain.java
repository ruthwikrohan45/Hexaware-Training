
import java.util.*;

// Common interface for Product and Supplier
interface HasId {
    String getId();
}

// Product class
class Product implements HasId, Comparable<Product> {
    String sku;
    String name;
    String category;
    int stock;

    Product(String sku, String name, String category, int stock) {
        this.sku = sku;
        this.name = name;
        this.category = category;
        this.stock = stock;
    }

    public String getId() {
        return sku;
    }

    // Natural sorting: category, stock descending, name
    public int compareTo(Product p) {
        int result = category.compareTo(p.category);

        if (result == 0) {
            result = Integer.compare(p.stock, stock);
        }

        if (result == 0) {
            result = name.compareTo(p.name);
        }

        return result;
    }

    public String toString() {
        return sku + " - " + name + " - " + category + " - Stock: " + stock;
    }
}

// Supplier class
class Supplier implements HasId {
    String supplierId;
    String name;

    Supplier(String supplierId, String name) {
        this.supplierId = supplierId;
        this.name = name;
    }

    public String getId() {
        return supplierId;
    }

    public String toString() {
        return supplierId + " - " + name;
    }
}

// Generic Repository
class Repository<T extends HasId> {
    HashMap<String, T> data = new HashMap<>();

    void add(T item) {
        data.put(item.getId(), item);
    }

    T find(String id) {
        return data.get(id);
    }

    void remove(String id) {
        data.remove(id);
    }

    void display() {
        for (T item : data.values()) {
            System.out.println(item);
        }
    }
}

// Main class
public class Main {

    // Inventory stored using HashMap
    static HashMap<String, Product> inventory = new HashMap<>();

    // Recent stock movements
    static ArrayDeque<String> movements = new ArrayDeque<>();

    // Add product
    static void addProduct(Product p) {
        inventory.put(p.sku, p);
        System.out.println("Product added: " + p.name);
    }

    // Update stock
    static void updateStock(String sku, int newStock) {
        Product p = inventory.get(sku);

        if (p != null) {
            p.stock = newStock;
            System.out.println("Stock updated: " + p.name);
            addMovement(sku + " stock updated to " + newStock);
        } else {
            System.out.println("Product not found");
        }
    }

    // Remove product
    static void removeProduct(String sku) {
        if (inventory.containsKey(sku)) {
            inventory.remove(sku);
            System.out.println("Product removed: " + sku);
        } else {
            System.out.println("Product not found");
        }
    }

    // Display low-stock products
    static void lowStock() {
        System.out.println("\nLow Stock Products:");

        for (Product p : inventory.values()) {
            if (p.stock < 10) {
                System.out.println(p);
            }
        }
    }

    // Store recent stock movements
    static void addMovement(String movement) {
        movements.addFirst(movement);

        if (movements.size() > 10) {
            movements.removeLast();
        }
    }

    public static void main(String[] args) {

        // TASK 1: HashMap
        System.out.println("TASK 1: INVENTORY");

        addProduct(new Product("P101", "Laptop", "Electronics", 20));
        addProduct(new Product("P102", "Mouse", "Electronics", 5));
        addProduct(new Product("P103", "Chair", "Furniture", 15));
        addProduct(new Product("P104", "Table", "Furniture", 8));

        updateStock("P102", 12);
        updateStock("P104", 6);
        removeProduct("P103");

        lowStock();

        // TASK 2: Comparable and Comparator
        System.out.println("\nTASK 2: SORTING");

        List<Product> products =
                new ArrayList<>(inventory.values());

        // Comparable sorting
        Collections.sort(products);

        System.out.println("\nNatural Order:");
        for (Product p : products) {
            System.out.println(p);
        }

        // Comparator sorting by stock descending
        products.sort((a, b) ->
                Integer.compare(b.stock, a.stock));

        System.out.println("\nStock Descending:");
        for (Product p : products) {
            System.out.println(p);
        }

        // Comparator sorting by name
        products.sort((a, b) ->
                a.name.compareTo(b.name));

        System.out.println("\nName Order:");
        for (Product p : products) {
            System.out.println(p);
        }

        // TASK 3: ArrayDeque
        System.out.println("\nTASK 3: RECENT MOVEMENTS");

        addMovement("P101 stock updated to 25");
        addMovement("P102 stock updated to 12");
        addMovement("P104 stock updated to 6");

        for (String m : movements) {
            System.out.println(m);
        }

        // TASK 4: Generic Repository
        System.out.println("\nTASK 4: GENERIC REPOSITORY");

        Repository<Product> productRepo = new Repository<>();

        productRepo.add(new Product(
                "P105", "Keyboard", "Electronics", 30));

        System.out.println("Products:");
        productRepo.display();

        Repository<Supplier> supplierRepo = new Repository<>();

        supplierRepo.add(new Supplier("S101", "ABC Suppliers"));
        supplierRepo.add(new Supplier("S102", "XYZ Suppliers"));

        System.out.println("\nSuppliers:");
        supplierRepo.display();

        // TASK 5: Autoboxing and Integer Cache
        System.out.println("\nTASK 5: AUTOBOXING");

        int number = 100;
        Integer obj = number;

        System.out.println("Autoboxing: " + obj);

        Integer a = 100;
        Integer b = 100;

        System.out.println(a == b);
        System.out.println(a.equals(b));

        Integer x = 200;
        Integer y = 200;

        System.out.println(x == y);
        System.out.println(x.equals(y));
    }
}
