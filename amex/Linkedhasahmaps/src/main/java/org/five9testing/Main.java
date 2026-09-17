package org.five9testing;

import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Set;

public class Main {



    public static void main(String[] args) {
        System.out.println("Hello world!");
       HashMap<String,String> capitalCities = new HashMap<String, String>();

        // Add keys and values (Country, City)
        capitalCities.put("England", "London");
        capitalCities.put("India", "New Dehli");
        capitalCities.put("Austria", "Wien");
        capitalCities.put("Norway", "Oslo");
        capitalCities.put("Norway", "Oslo"); // Duplicate
        capitalCities.put("USA", "Washington DC");

        System.out.println(capitalCities);

        for (String i : capitalCities.keySet()) {
            System.out.println(i);
        }
    }
}
