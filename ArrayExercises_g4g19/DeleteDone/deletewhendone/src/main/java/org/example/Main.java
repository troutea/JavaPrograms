package org.example;

public class Main {

    public void fullThrottle() {
        System.out.println("The car is going as fast as it can");
    }

    public void speed(int maxSpeed) {
        System.out.println("Max speed is: " + maxSpeed);
    }


    public static void main(String[] args) {
        System.out.println("Hello world!");
        Main myCar = new Main();
        myCar.fullThrottle();
        myCar.speed(20);
    }
}
