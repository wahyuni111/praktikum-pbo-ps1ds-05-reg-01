package caca.guided.guided3.iteration;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Object> list = new ArrayList<>();
        list.add(200);
        list.add("Hello");
        list.add(235);
        list.add("Donny");

        System.out.println("Normal loop");
        for (int i = 0; i < list.size(); i++) {
            System.out.println(list.get(i));
        }

        System.out.println("for-element loop");
        for (Object o : list) {
            System.out.println(o);
        }

        System.out.println("loop using iterator");
        Iterator<Object> itr = list.iterator();
        while (itr.hasNext()) {
            System.out.println(itr.next());
        }

        System.out.println("loop using lambda expression");
        list.forEach(o -> System.out.println(o));

        System.out.println("loop using reference");
        list.forEach(System.out::println);
    }
}