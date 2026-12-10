/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package exswitch2_notaporletra;

import java.util.Scanner;

/**
 *
 * @author tata
 */
public class ExSwitch2_NotaporLetra {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner kb = new Scanner(System.in);
        
        System.out.println("Enter a Grade");

        String grade = kb.nextLine();

        switch (grade) {

            case "A":
            case "B":
                System.out.println("Well Done");
                break;

            case "C":
                System.out.println("Pass");
                break;

            case "D":
                System.out.println("Repeat");
                break;

            default:
                System.out.println("Invalid grade");

        }

    }

}
