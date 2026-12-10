/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package exp3positive_negative;

import java.util.Scanner;

/**
 *
 * @author tata
 */
public class ExP3Positive_Negative {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner kb = new Scanner(System.in);

        int pos = 0;
        int neg = 0;

        for (int i = 1; i <= 5; i++) {
            System.out.println("Enter a number");

            int num = kb.nextInt();

            if (num > 0) {
                pos++;

            } else {
                neg++;
            }
        }
        System.out.println("Positives: " + pos);
        System.out.println("Others: " + neg);

    }

}
