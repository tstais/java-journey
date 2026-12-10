/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package classex6;

import java.util.Scanner;

/**
 *
 * @author tata
 */
public class ClassEx6 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {

        Scanner kb = new Scanner(System.in);

        int space = 3;

        while (space > 0) {
            System.out.println("Enter age: ");

            int age = kb.nextInt();

            if (age >= 18) {
                System.out.println("Welcome in!");
                space = space - 1;
            } else {
                System.out.println("Too young");
            }
            
        }
        System.out.println("Club is full!");
    }

}
