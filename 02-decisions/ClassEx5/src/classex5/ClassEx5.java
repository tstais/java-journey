/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package classex5;

import java.util.Scanner;

/**
 *
 * @author tata
 */
public class ClassEx5 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {

        Scanner kb = new Scanner(System.in);

        System.out.println("Enter a number: ");
        String input = kb.nextLine();

        if (input.matches("[0-9]")) {

            int n = Integer.parseInt(input);
            System.out.println("Result: " + n * 2);
            
        } else {
            System.out.println("Error: not a number");
        }
    }
}