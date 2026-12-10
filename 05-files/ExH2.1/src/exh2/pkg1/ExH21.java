/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package exh2.pkg1;

import java.util.Scanner;
import java.io.FileReader;

/**
 *
 * @author tata
 */
public class ExH21 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {

        try {

            Scanner in = new Scanner(new FileReader("numbers.txt"));

            int sum = 0;
            int count = 0;

            while (in.hasNextInt()) {

                int current = in.nextInt();
                sum = sum + current;
                count++;
            }

            System.out.println("Count: " + count);
            System.out.println("Sum: " + sum);
            in.close();

        } catch (Exception e) {
            System.out.println("File Access error!");
        }
    }

}
