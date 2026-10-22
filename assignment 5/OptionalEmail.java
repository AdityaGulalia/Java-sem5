import java.util.Optional;

public class OptionalEmail {
    public static void main(String[] args) {

        // 1. Create an Optional containing an email
        Optional<String> email =
                Optional.of("student@gmail.com");

        // 2. Create an empty Optional
        Optional<String> emptyEmail = Optional.empty();

        // 3. Display email using ifPresent()
        System.out.print("Email: ");
        email.ifPresent(System.out::println);

        // 4. Provide a default email using orElse()
        String defaultEmail =
                emptyEmail.orElse("default@gmail.com");

        System.out.println("Default email: " + defaultEmail);

        // 5. Handle a missing email using orElseThrow()
        try {
            String result = emptyEmail.orElseThrow(
                    () -> new IllegalArgumentException(
                            "Email address is missing"));

            System.out.println(result);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }
}