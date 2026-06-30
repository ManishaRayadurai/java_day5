package kce.ac.in;

import java.util.*;

public class Ex9 {
    public static void main(String[] args) {
        TreeSet<Integer> marks = new TreeSet<>();

        marks.add(75);
        marks.add(90);
        marks.add(60);
        marks.add(85);
        marks.add(95);

        System.out.println("Sorted: " + marks);
        System.out.println("Descending: " + marks.descendingSet());
        System.out.println("First: " + marks.first());
        System.out.println("Last: " + marks.last());
        System.out.println("Contains 85: " + marks.contains(85));
        System.out.println("Less than 85: " + marks.headSet(85));
        System.out.println(">=85: " + marks.tailSet(85));

        marks.remove(60);

        System.out.println("Size: " + marks.size());
    }
}