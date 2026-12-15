import java.util.*;
import java.util.function.Consumer;
import java.util.function.Predicate;

public class EmployeeAttendanceManagement {

    public static void main(String[] args) {

        List<Double> attendance = Arrays.asList(95.0, 45.0, 80.0, 30.0, 100.0);

        Predicate<Double> eligible = a -> a >= 75;

        Consumer<Double> print = a ->
                System.out.println("Eligible Attendance: " + a + "%");

        attendance.forEach(a -> {
            if (eligible.test(a)) {
                print.accept(a);
            }
        });
    }
}