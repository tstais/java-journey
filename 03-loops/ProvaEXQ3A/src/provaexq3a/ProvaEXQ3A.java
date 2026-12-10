/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package provaexq3a;

import java.util.Scanner;

/**
 *
 * @author tata
 */
public class ProvaEXQ3A {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {

        Scanner kb = new Scanner(System.in);

        int total = 0;
        int fails = 0;

        for (int i = 1; i <= 5; i++) {

            System.out.println("Enter a mark");
            int mark = kb.nextInt();

            total = total + mark;

            if (mark >= 70) {
                System.out.println("Distinction");

            } else if (mark >= 40) {
                System.out.println("Pass");
            } else {
                System.out.println("Fail");
                fails++;
            }

        }

        System.out.println("Total: " + total);
        System.out.println("Fails: " + fails);

    }

}
