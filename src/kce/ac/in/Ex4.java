package kce.ac.in;

import java.util.*;

public class Ex4 {
    public static void main(String[] args) {
        LinkedList<String> customers = new LinkedList<>();

        customers.add("Ram");
        customers.add("Priya");
        customers.add("Kavi");

        customers.addFirst("Anu");
        customers.addLast("Ravi");

        System.out.println(customers.getFirst());
        System.out.println(customers.getLast());

        customers.removeFirst();
        customers.removeLast();

        System.out.println(customers.contains("Priya"));
        System.out.println(customers.size());
        System.out.println(customers);
    }
}
