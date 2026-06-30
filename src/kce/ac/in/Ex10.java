package kce.ac.in;

import java.util.*;

class Student implements Comparable<Student> {
    int rollNo;
    String name;
    int mark;

    Student(int rollNo, String name, int mark) {
        this.rollNo = rollNo;
        this.name = name;
        this.mark = mark;
    }

    public int compareTo(Student s) {
        return this.rollNo - s.rollNo;
    }

    public String toString() {
        return "Roll No: " + rollNo + ", Name: " + name + ", Mark: " + mark;
    }
}

public class Ex10 {
    public static void main(String[] args) {
        TreeSet<Student> students = new TreeSet<>();

        students.add(new Student(103, "Ravi", 78));
        students.add(new Student(101, "Arul", 85));
        students.add(new Student(105, "Kavi", 88));
        students.add(new Student(102, "Priya", 90));
        students.add(new Student(104, "Meena", 80));

        for (Student s : students) {
            System.out.println(s);
        }
    }
}
