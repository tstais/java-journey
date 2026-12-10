/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package pkg4.q5;

import java.util.Scanner;

/**
 *
 * @author tata
 */
public class Q5 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {

        Scanner kb = new Scanner(System.in);

        int total = 0;

        for (int i = 1; i <= 5; i++) {

            System.out.println("Enter code (1-3): ");
            int code = kb.nextInt();

            switch (code) {

                case 1:
                    total = total + 2;
                    break;

                case 2:
                    total = total + 3;
                    break;

                case 3:
                    total = total + 5;
                    break;

                default:
                    System.out.println("Invalid code");
                    break;
            }
        }
        System.out.println("Total: " + total);
    }

}
