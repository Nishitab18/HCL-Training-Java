import java.util.Optional;

public class Day4A {

    public static void main(String[] args) {

        // Optional.of()
        Optional<String> a = Optional.of("Kishore");

        // Optional.ofNullable()
        Optional<String> b = Optional.ofNullable(null);

        // Optional.empty()
        Optional<String> c = Optional.empty();

        // Printing Optional values
        System.out.println(a);
        System.out.println(b);
        System.out.println(c);

        // Checking whether values are present
        System.out.println(a.isPresent());
        System.out.println(b.isPresent());

        // Getting the value
        System.out.println(a.get());

        // Providing a default value
        System.out.println(b.orElse("Default Name"));

    }
}