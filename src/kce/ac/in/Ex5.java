package kce.ac.in;

import java.util.*;

public class Ex5 {
    public static void main(String[] args) {
        Vector<Integer> trans = new Vector<>();

        trans.add(1001);
        trans.add(1002);
        trans.add(1003);
        trans.add(1004);
        trans.add(1005);

        trans.add(1001);

        System.out.println(trans);
        System.out.println("Size: " + trans.size());
        System.out.println(trans.contains(1003));
    }
}