package guided.gd3;

public class Example implements Myinterface {
    @Override
    public void existingMethod(String str) {
        System.out.println("String is: " + str);
    }
    public static void main(String[] args) {
        Example obj = new Example();
        obj.newMethod();
        Myinterface.anotherNewMethod();
        obj.existingMethod("Java 8 is easy to learn");
    }
}