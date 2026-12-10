/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package simulado1.q1;

import java.util.Scanner;

/**
 *
 * @author tata
 */
public class Simulado1Q1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {

        Scanner kb = new Scanner(System.in);

        System.out.println("Enter height: ");
        int height = kb.nextInt();

        System.out.println("Enter age: ");
        int age = kb.nextInt();

        if (height >= 120) {

            {

                if (age >= 12) {
                    System.out.println("Ride allowed");

                } else {
                    System.out.println("With an adult");
                }
            }
        }
        System.out.println("Too short");
    }

}
