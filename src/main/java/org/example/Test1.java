package org.example;

public class Test1 {

    public static void main(String[] args) {
        Counter1 c1 = new Counter1();   // Step A
        Counter1 c2 = new Counter1();
        Counter1 c3 = new Counter1();// Step B
        System.out.println(c1.count + " " + c2.count + " " + c3.count+" "+Counter1.totalCreated); // Step C
    }
}
