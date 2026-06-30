package kce.ac.in;

import java.util.*;

public class Ex3 {
    public static void main(String[] args) {
        LinkedList<String> products = new LinkedList<>();

        products.add("Laptop");
        products.add("Mouse");
        products.add("Keyboard");

        products.addFirst("Monitor");
        products.addLast("Printer");

        products.removeFirst();
        products.removeLast();

        System.out.println(products);
    }
}