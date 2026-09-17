package org.example;

//public class Main {
//    public static void main(String[] args) {
//        System.out.println("Hello world!");
//    }
//}

class Dog {

    public boolean canRun() {
        return true;
    }
}
    interface CanRun { boolean canRanFast(); }

    class ShihTzu extends Dog implements CanRun {
        public boolean canRanFast()
        {
            return false;
        }

        public int weight = 6;

        public static void main(String[] args) {
            ShihTzu shihTzu = new ShihTzu();
            System.out.println(shihTzu.weight);
            Dog dog = shihTzu;
            System.out.println(dog.canRun());
            CanRun canRun = shihTzu;
            System.out.println(canRun.canRanFast());
        }
    }
