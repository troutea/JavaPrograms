package org.five9testing;


import java.util.Scanner;

//Read a name from input and print a greeting.
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String name = sc.nextLine().trim();
        System.out.println("Hello," + name +"!");
        System.out.println("Welcome to programming!");
    }
}
