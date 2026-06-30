package kce.ac.in;

import java.util.*;

public class Ex1 {
    public static void main(String[] args) {
        ArrayList<String> students = new ArrayList<>();

        students.add("Arul");
        students.add("Priya");
        students.add("Ravi");
        students.add("Kavi");
        students.add("Meena");

        System.out.println("Student Names: " + students);

        students.add("Arul"); // duplicate
        students.add(null);   // null value

        System.out.println("After adding duplicate and null: " + students);
        System.out.println("Size: " + students.size());
    }
}