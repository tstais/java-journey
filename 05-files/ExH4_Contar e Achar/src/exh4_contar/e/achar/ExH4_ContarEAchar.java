/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package exh4_contar.e.achar;

import java.util.Scanner;
import java.io.FileReader;

/**
 *
 * @author tata
 */
public class ExH4_ContarEAchar {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {

        try {

            Scanner in = new Scanner(new FileReader("numbersH4.txt"));

            int count = 0;
            int largest = 0;

            while (in.hasNextInt()) {

                int current = in.nextInt();
                count++;

                if (current > largest) {
                    largest = current;
                }

            }
            System.out.println("Count: " + count);
            System.out.println("Largest: " + largest);
            in.close();

        } catch (Exception e) {
            System.out.println("File access error!");
        }
    }
}
