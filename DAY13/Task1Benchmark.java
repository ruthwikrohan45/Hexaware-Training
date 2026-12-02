
public class Task1Benchmark {
    public static void main(String[] args) {

        long start, end;

        // String concatenation
        start = System.nanoTime();

        String s = "";

        for (int i = 1; i <= 1000; i++) {
            s = s + "Item " + i + " Price: 100\n";
        }

        end = System.nanoTime();
        System.out.println("String Time: " + (end - start) + " ns");


        // StringBuilder
        start = System.nanoTime();

        StringBuilder sb = new StringBuilder();

        for (int i = 1; i <= 1000; i++) {
            sb.append("Item ").append(i)
              .append(" Price: 100\n");
        }

        end = System.nanoTime();
        System.out.println("StringBuilder Time: " + (end - start) + " ns");


        // StringBuffer
        start = System.nanoTime();

        StringBuffer sf = new StringBuffer();

        for (int i = 1; i <= 1000; i++) {
            sf.append("Item ").append(i)
              .append(" Price: 100\n");
        }

        end = System.nanoTime();
        System.out.println("StringBuffer Time: " + (end - start) + " ns");
    }
}
