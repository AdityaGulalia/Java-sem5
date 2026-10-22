import java.time.LocalDate;
import java.time.LocalTime;
import java.time.temporal.ChronoUnit;
import java.util.Optional;

public class EventManager {
    public static void main(String[] args) {

        // Event details
        String eventName = "Java Workshop";
        LocalDate eventDate = LocalDate.now().plusDays(5);
        LocalTime startTime = LocalTime.of(10, 0);

        // Optional venue
        Optional<String> venue =
                Optional.of("Main Auditorium");

        // Display event details
        System.out.println("Event Name: " + eventName);
        System.out.println("Event Date: " + eventDate);
        System.out.println("Start Time: " + startTime);

        // Check event date
        LocalDate today = LocalDate.now();

        if (eventDate.isAfter(today)) {
            System.out.println("Event is in the future.");
        } else if (eventDate.isEqual(today)) {
            System.out.println("Event is today.");
        } else {
            System.out.println("Event is in the past.");
        }

        // Calculate days remaining
        long daysRemaining =
                ChronoUnit.DAYS.between(today, eventDate);

        System.out.println(
                "Days remaining: " + daysRemaining);

        // Calculate end time after two hours
        LocalTime endTime = startTime.plusHours(2);

        System.out.println("End Time: " + endTime);

        // Display venue or default message
        System.out.println(
                "Venue: " + venue.orElse("Venue not specified"));
    }
}