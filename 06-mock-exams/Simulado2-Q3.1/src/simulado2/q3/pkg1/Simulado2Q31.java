/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package simulado2.q3.pkg1;

import java.util.Scanner;

/**
 *
 * @author tata
 */
public class Simulado2Q31 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {

        Scanner kb = new Scanner(System.in);

        int valid = 0;
        int invalid = 0;
        int total = 0;
        int lowest = 100;

        for (int i = 1; i <= 8; i++) {

            System.out.println("Enter mark: ");
            int mark = kb.nextInt();

            if (mark < 0 || mark > 100) {
                invalid++;

            } else {
                valid++;
                total = total + mark;

                if (mark < lowest) {
                    lowest = mark;
                }
            }

        }
        System.out.println("Valid: " + valid);
        System.out.println("Invalid: " + invalid);
        System.out.println("Lowest: " + lowest);

        double average = (double) total / valid;
        System.out.println("Average: " + average);

    }

}
