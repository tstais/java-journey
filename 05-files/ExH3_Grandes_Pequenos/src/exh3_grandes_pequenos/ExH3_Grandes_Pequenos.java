/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package exh3_grandes_pequenos;

import java.util.Scanner;
import java.io.FileReader;

/**
 *
 * @author tata
 */
public class ExH3_Grandes_Pequenos {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {

        try {

            Scanner in = new Scanner(new FileReader("numbersH3.txt"));

            int bigCount = 0;
            int smallCount = 0;

            while (in.hasNextInt()) {

                int current = in.nextInt();

                if (current > 100) {
                    bigCount++;

                } else {
                    smallCount++;
                }
            }

            System.out.println("Over 100: " + bigCount);
            System.out.println("100 or less: " + smallCount);
            in.close();

        } catch (Exception e) {
            System.out.println("File access error!");
        }

    }

}
