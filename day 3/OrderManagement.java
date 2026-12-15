import java.util.*;
import java.util.stream.Collectors;

class Order {
    int orderId;
    String customerName;
    String product;
    String category;
    double amount;
    String status;
    String city;

    Order(int orderId, String customerName, String product,
          String category, double amount, String status, String city) {
        this.orderId = orderId;
        this.customerName = customerName;
        this.product = product;
        this.category = category;
        this.amount = amount;
        this.status = status;
        this.city = city;
    }

    public String toString() {
        return orderId + " " + customerName + " " + product + " " +
               category + " " + amount + " " + status + " " + city;
    }
}

public class OrderManagement {

    public static void main(String[] args) {

        List<Order> orders = Arrays.asList(
            new Order(101, "Nisha", "Laptop", "Electronics", 60000, "Delivered", "Hyderabad"),
            new Order(102, "Rahul", "Phone", "Electronics", 30000, "Pending", "Chennai"),
            new Order(103, "Priya", "Shoes", "Fashion", 5000, "Delivered", "Hyderabad"),
            new Order(104, "Arjun", "Watch", "Fashion", 8000, "Cancelled", "Bangalore"),
            new Order(105, "Sneha", "Tablet", "Electronics", 25000, "Delivered", "Chennai")
        );

        System.out.println("Orders with amount above 20000:");

        orders.stream()
              .filter(o -> o.amount > 20000)
              .forEach(System.out::println);

        System.out.println("\nDelivered Orders:");

        orders.stream()
              .filter(o -> o.status.equals("Delivered"))
              .forEach(System.out::println);

        System.out.println("\nOrders sorted by amount:");

        orders.stream()
              .sorted(Comparator.comparingDouble(o -> o.amount))
              .forEach(System.out::println);

        Order highest = orders.stream()
                .max(Comparator.comparingDouble(o -> o.amount))
                .get();

        Order lowest = orders.stream()
                .min(Comparator.comparingDouble(o -> o.amount))
                .get();

        System.out.println("\nHighest Order: " + highest);
        System.out.println("Lowest Order: " + lowest);

        double totalSales = orders.stream()
                .mapToDouble(o -> o.amount)
                .sum();

        System.out.println("\nTotal Sales: " + totalSales);

        long count = orders.stream().count();

        System.out.println("Number of Orders: " + count);

        System.out.println("\nGroup by Category:");

        Map<String, List<Order>> categoryGroup = orders.stream()
                .collect(Collectors.groupingBy(o -> o.category));

        categoryGroup.forEach((category, list) ->
                System.out.println(category + " : " + list));

        System.out.println("\nGroup by City:");

        Map<String, List<Order>> cityGroup = orders.stream()
                .collect(Collectors.groupingBy(o -> o.city));

        cityGroup.forEach((city, list) ->
                System.out.println(city + " : " + list));

        double average = orders.stream()
                .mapToDouble(o -> o.amount)
                .average()
                .orElse(0);

        System.out.println("\nAverage Order Amount: " + average);
    }
}