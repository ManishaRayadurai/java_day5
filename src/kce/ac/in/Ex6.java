package kce.ac.in;

import java.util.*;

public class Ex6 {
    public static void main(String[] args) {
        HashSet<Integer> roll = new HashSet<>();

        roll.add(101);
        roll.add(102);
        roll.add(103);
        roll.add(101);
        roll.add(104);
        roll.add(102);

        System.out.println(roll);
    }
}