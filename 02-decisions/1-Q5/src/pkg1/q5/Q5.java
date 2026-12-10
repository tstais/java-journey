/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package pkg1.q5;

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

        System.out.println("Enter number");
        int num = kb.nextInt();

        if (num > 0) {
            
            if (num % 2 == 0) {
                System.out.println("Positive even");
                
            } else { 
                System.out.println("Positive odd"); 
            }
            
            } else { 
            System.out.println("Not positive");

        }

    }

}
