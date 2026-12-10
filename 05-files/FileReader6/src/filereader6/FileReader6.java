/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package filereader6;

import java.io.FileReader;
import java.util.Scanner;

/**
 *
 * @author tata
 */
public class FileReader6 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {

        try {

            Scanner in = new Scanner(new FileReader("levels.txt"));

            int largest = 0;
            int smallest = 1000;

            while (in.hasNextInt()) {
                int current = in.nextInt();

                if (current > largest) {
                    largest = current;

                }

                if (current < smallest) {
                    smallest = current;
                }

            }
            System.out.println("Largest: " + largest);
            System.out.println("Samllest: " + smallest);

            int difference = largest - smallest;
            System.out.println("Difference: " + difference);

            in.close();

        } catch (Exception e) {
            System.out.println("File access error!");
        }
    }
}
