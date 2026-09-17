package org.example;


import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class Main {

    public static void main(String[] args) {
        System.out.println("Hello world!");

        try (FileInputStream input = new FileInputStream("image.bmp");
             FileOutputStream output = new FileOutputStream("copy.jpg")) {

            int i;
            while ((i = input.read()) != -1) {
                output.write(i);  // write the raw byte to the new file
            }

            System.out.println("File copied successfully.");

        } catch (IOException e) {
            System.out.println("Error handling file.");
        }


}
}
