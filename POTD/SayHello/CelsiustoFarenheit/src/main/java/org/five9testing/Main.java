package org.five9testing;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int celsius = Integer.parseInt(sc.nextLine().trim());
        float fahrenheit = celsius * 9/5 + 32;
        System.out.println(celsius + " Celsius = " + fahrenheit  + " Fahrenheit");
    }
}
