package guided.gd2;

public class Main {
    public static void main(String[] args) {
        Payable item = new Invoice("01234", "seat", 2, 375.00);

        System.out.println("=== Uji Interface Payable (gd2) ===");
        System.out.println(item);
        System.out.printf("Payment due: $%,.2f%n", item.getPaymentAmount());
    }
}