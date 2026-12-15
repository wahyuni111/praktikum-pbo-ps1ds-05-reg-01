package guided.gd1;

public class Main {
    public static void main(String[] args) {

        SalariedEmployee salariedEmployee = new SalariedEmployee(
                "John", "Smith", "111-11-1111", 800.00);

        System.out.println("=== Uji Abstract Class (gd1) ===");
        System.out.println(salariedEmployee);
        System.out.printf("Earned: $%,.2f%n", salariedEmployee.earnings());
    }
}