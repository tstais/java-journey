/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package provaex2f;

import java.util.Scanner;

/**
 *
 * @author tata
 */
public class ProvaEx2F {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner kb = new Scanner(System.in);

        System.out.println("Enter your score");
        int score = kb.nextInt();

        if (score >= 70) {
            System.out.println("Distinction");

        } else if (score >= 40) {

            System.out.println("Pass");

        } else {
            System.out.println("Fail");

        }

    }

}
