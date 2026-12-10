/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package pkg1.q3;

import java.util.Scanner;

/**
 *
 * @author tata
 */
public class Q3 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner kb = new Scanner(System.in);

        System.out.println("Enter your first number: ");
        int first = kb.nextInt();

        System.out.println("Enter second number: ");
        int second = kb.nextInt();

        if (first > second) {
            System.out.println("First is larger");

        } else if (second > first) {
            System.out.println("Second is larger");

        } else {
            System.out.println("They are equal");

        }
    }

}
