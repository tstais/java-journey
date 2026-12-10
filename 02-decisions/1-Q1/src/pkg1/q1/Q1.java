/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package pkg1.q1;

import java.util.Scanner;

/**
 *
 * @author tata
 */
public class Q1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {

        Scanner kb = new Scanner(System.in);

        System.out.println("Enter your age:");

        int age = kb.nextInt();

        if (age >= 18) {
            System.out.println("You can vote");
        } else {
            System.out.println("You cannot vote yet");

        }

    }

}
