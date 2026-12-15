import java.time.*;
import java.time.format.DateTimeFormatter;

public class Day4B {

    public static void main(String[] args) {

        // Current Date
        LocalDate date = LocalDate.now();

        // Current Time
        LocalTime time = LocalTime.now();

        // Current Date and Time
        LocalDateTime dateTime = LocalDateTime.now();

        System.out.println("Date: " + date);
        System.out.println("Time: " + time);
        System.out.println("Date and Time: " + dateTime);

        // Adding days and months
        System.out.println("After 5 Days: " + date.plusDays(5));

        System.out.println("After 2 Months: " + date.plusMonths(2));

        // Period example
        LocalDate dob = LocalDate.of(2005, 5, 20);

        Period p = Period.between(dob, date);

        System.out.println("Age: " + p.getYears());

        // Duration example
        LocalTime start = LocalTime.of(10, 0);

        LocalTime end = LocalTime.of(12, 30);

        Duration d = Duration.between(start, end);

        System.out.println("Duration: " + d.toHours() + " Hours");

        // Date formatting
        DateTimeFormatter f =
                DateTimeFormatter.ofPattern("dd-MM-yyyy");

        System.out.println("Formatted Date: " + date.format(f));

    }
}