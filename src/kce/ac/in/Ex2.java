package kce.ac.in;

import java.util.*;

public class Ex2 {
    public static void main(String[] args) {
        ArrayList<String> emp = new ArrayList<>();

        emp.add("Raj");
        emp.add("Kumar");
        emp.add("Anu");
        emp.add("Divya");

        emp.add(2, "Siva");
        emp.remove("Anu");

        System.out.println(emp.contains("Raj"));
        System.out.println(emp.indexOf("Siva"));

        emp.set(1, "Hari");

        System.out.println(emp.get(2));
        System.out.println(emp.isEmpty());
        System.out.println(emp.size());

        emp.clear();
        System.out.println(emp);
    }
}