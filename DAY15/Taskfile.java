
import java.util.Optional;
import java.util.function.Function;

@FunctionalInterface
interface DiscountRule {

    double apply(double fee);

    default void displayRule(String name) {
        System.out.println(name + " discount configured");
    }
}

class Student {

    private String name;
    private String email;

    Student(String name) {
        this.name = name;
    }

    Student(String name, String email) {
        this.name = name;
        this.email = email;
    }

    public String getName() {
        return name;
    }

    public Optional<String> getEmail() {
        return Optional.ofNullable(email);
    }
}

class FeeUtils {

    public static double applyEarlyBird(double fee) {
        return fee * 0.90;
    }

    public static void display(String message) {
        System.out.println(message);
    }
}

class DiscountService {

    public double applySibling(double fee) {
        return fee * 0.95;
    }

    public double applyScholarship(double fee) {
        return fee * 0.85;
    }
}

class ProceduralFeeCalculator {

    public double calculateFee(double fee, boolean earlyBird,
                               boolean sibling, boolean scholarship) {

        if (earlyBird) {
            fee = fee * 0.90;
        }

        if (sibling) {
            fee = fee * 0.95;
        }

        if (scholarship) {
            fee = fee * 0.85;
        }

        return fee;
    }
}

class FunctionalFeeCalculator {

    private Function<Double, Double> earlyBird;
    private Function<Double, Double> sibling;
    private Function<Double, Double> scholarship;

    FunctionalFeeCalculator(DiscountRule earlyBird,
                            DiscountRule sibling,
                            DiscountRule scholarship) {

        this.earlyBird = fee -> earlyBird.apply(fee);
        this.sibling = fee -> sibling.apply(fee);
        this.scholarship = fee -> scholarship.apply(fee);
    }

    public double calculateFee(double fee, boolean early,
                               boolean siblingEligible,
                               boolean scholarshipEligible) {

        if (early) {
            fee = earlyBird.apply(fee);
        }

        if (siblingEligible) {
            fee = sibling.apply(fee);
        }

        if (scholarshipEligible) {
            fee = scholarship.apply(fee);
        }

        return fee;
    }
}

class BadStudent {

    Optional<String> email;
}

public class Main {

    public static void main(String[] args) {

        double originalFee = 50000;

        // TASK 1: Custom Functional Interface

        System.out.println("TASK 1: DISCOUNT RULES");

        DiscountRule earlyBirdRule = fee -> fee * 0.90;
        DiscountRule siblingRule = fee -> fee * 0.95;
        DiscountRule scholarshipRule = fee -> fee * 0.85;

        earlyBirdRule.displayRule("Early Bird");
        siblingRule.displayRule("Sibling");
        scholarshipRule.displayRule("Scholarship");


        // TASK 2: Function andThen and compose

        System.out.println("\nTASK 2: DISCOUNT CHAINING");

        Function<Double, Double> earlyBird =
                fee -> {
                    System.out.println("Applying Early Bird Discount");
                    return earlyBirdRule.apply(fee);
                };

        Function<Double, Double> sibling =
                fee -> {
                    System.out.println("Applying Sibling Discount");
                    return siblingRule.apply(fee);
                };

        Function<Double, Double> scholarship =
                fee -> {
                    System.out.println("Applying Scholarship Discount");
                    return scholarshipRule.apply(fee);
                };

        System.out.println("\nUsing andThen:");

        Function<Double, Double> andThenChain =
                earlyBird.andThen(sibling).andThen(scholarship);

        double andThenResult = andThenChain.apply(originalFee);

        System.out.println("Final Fee: " + andThenResult);


        System.out.println("\nUsing compose:");

        Function<Double, Double> composeChain =
                scholarship.compose(sibling).compose(earlyBird);

        double composeResult = composeChain.apply(originalFee);

        System.out.println("Final Fee: " + composeResult);


        // TASK 3: Refactoring Procedural Class

        System.out.println("\nTASK 3: PROCEDURAL VS FUNCTIONAL");

        ProceduralFeeCalculator procedural =
                new ProceduralFeeCalculator();

        double proceduralResult =
                procedural.calculateFee(originalFee, true, true, true);

        FunctionalFeeCalculator functional =
                new FunctionalFeeCalculator(
                        earlyBirdRule,
                        siblingRule,
                        scholarshipRule
                );

        double functionalResult =
                functional.calculateFee(originalFee, true, true, true);

        System.out.println("Procedural Fee: " + proceduralResult);
        System.out.println("Functional Fee: " + functionalResult);


        // TASK 4: Four Types of Method References

        System.out.println("\nTASK 4: METHOD REFERENCES");

        // 1. Static Method Reference

        Function<Double, Double> staticReference =
                FeeUtils::applyEarlyBird;

        System.out.println(
                "Static Reference: " + staticReference.apply(originalFee)
        );


        // 2. Bound Instance Method Reference

        DiscountService service = new DiscountService();

        Function<Double, Double> boundReference =
                service::applySibling;

        System.out.println(
                "Bound Instance Reference: " + boundReference.apply(originalFee)
        );


        // 3. Unbound Instance Method Reference

        Function<String, String> unboundReference =
                String::toUpperCase;

        System.out.println(
                "Unbound Instance Reference: " +
                        unboundReference.apply("student")
        );


        // 4. Constructor Reference

        Function<String, Student> constructorReference =
                Student::new;

        Student student = constructorReference.apply("Rahul");

        System.out.println(
                "Constructor Reference: " + student.getName()
        );


        // TASK 5: Optional Misuse and Correction

        System.out.println("\nTASK 5: OPTIONAL");

        // Misuse 1: Optional as a field

        BadStudent badStudent = new BadStudent();
        badStudent.email = Optional.of("rahul@gmail.com");

        // Correct: Use String as a field and Optional as return type

        Student correctStudent =
                new Student("Rahul", "rahul@gmail.com");

        correctStudent.getEmail().ifPresent(
                email -> System.out.println("Correct Email: " + email)
        );


        // Misuse 2: Optional as a method parameter

        displayBad(Optional.of("Scholarship"));

        // Correct: Accept normal String parameter

        displayCorrect("Scholarship");


        // Misuse 3: isPresent() followed by get()

        Optional<String> badValue = Optional.of("Early Bird");

        if (badValue.isPresent()) {
            System.out.println("Misused Optional: " + badValue.get());
        }


        // Correct: Use ifPresent()

        Optional<String> correctValue = Optional.of("Early Bird");

        correctValue.ifPresent(
                value -> System.out.println("Correct Optional: " + value)
        );


        // Optional with orElse()

        Optional<String> emptyValue = Optional.empty();

        String result = emptyValue.orElse("No Discount");

        System.out.println("Default Value: " + result);

    }

    // Misused Optional parameter

    public static void displayBad(Optional<String> discount) {
        discount.ifPresent(System.out::println);
    }

    // Correct method parameter

    public static void displayCorrect(String discount) {
        System.out.println("Correct Parameter: " + discount);
    }
}
