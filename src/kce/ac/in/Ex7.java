package kce.ac.in;

import java.util.*;

public class Ex7 {
    public static void main(String[] args) {
        LinkedHashSet<Integer> reg = new LinkedHashSet<>();

        reg.add(201);
        reg.add(202);
        reg.add(203);
        reg.add(201);
        reg.add(204);
        reg.add(205);

        System.out.println(reg);
    }
}