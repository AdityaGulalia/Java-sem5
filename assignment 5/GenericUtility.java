import java.util.Objects;
import java.util.Optional;

class Utility {

    // 1. Check whether two objects are equal
    public static <T> boolean isEqual(T a, T b) {
        return Objects.equals(a, b);
    }

    // 2. Return the value or a default
    public static <T> T getDefault(
            Optional<T> value, T defaultValue) {
        Objects.requireNonNull(value, "Optional cannot be null");
        return value.orElse(defaultValue);
    }

    // 3. Return the larger comparable object
    public static <T extends Comparable<T>> T max(T a, T b) {
        Objects.requireNonNull(a, "First value cannot be null");
        Objects.requireNonNull(b, "Second value cannot be null");

        return a.compareTo(b) >= 0 ? a : b;
    }

    // 4. Check whether an object is null
    public static boolean isNull(Object obj) {
        return Objects.isNull(obj);
    }
}

public class GenericUtility {
    public static void main(String[] args) {

        // Test isEqual()
        System.out.println(
                "Strings equal: "
                + Utility.isEqual("Java", "Java"));

        System.out.println(
                "Integers equal: "
                + Utility.isEqual(10, 20));

        // Test getDefault()
        Optional<String> name = Optional.of("Rahul");
        Optional<String> empty = Optional.empty();

        System.out.println(
                "Name: "
                + Utility.getDefault(name, "Guest"));

        System.out.println(
                "Default name: "
                + Utility.getDefault(empty, "Guest"));

        // Test max()
        System.out.println(
                "Maximum integer: "
                + Utility.max(10, 25));

        System.out.println(
                "Maximum string: "
                + Utility.max("Apple", "Banana"));

        // Test isNull()
        String text = null;

        System.out.println(
                "Is text null? "
                + Utility.isNull(text));

        System.out.println(
                "Is name null? "
                + Utility.isNull("Java"));
    }
}