import java.util.function.*;

public class ShoppingApplication {

    public static void main(String[] args) {

        Supplier<String> welcome = () -> "Welcome to Shopping Application";

        Function<Double, Double> gst = price -> price * 18 / 100;

        BiFunction<Double, Integer, Double> totalBill =
                (price, quantity) -> price * quantity;

        Function<Double, Double> discount =
                amount -> amount * 10 / 100;

        BiFunction<Double, Double, Double> finalAmount =
                (total, discountAmount) -> {
                    double finalPayable = total - discountAmount;
                    return finalPayable;
                };

        double price = 1000;
        int quantity = 2;

        System.out.println(welcome.get());

        double gstAmount = gst.apply(price);
        System.out.println("18% GST: " + gstAmount);

        double total = totalBill.apply(price, quantity);
        System.out.println("Total Bill: " + total);

        double discountAmount = discount.apply(total);
        System.out.println("10% Discount: " + discountAmount);

        double payable = finalAmount.apply(total, discountAmount);
        System.out.println("Final Payable Amount: " + payable);
    }
}