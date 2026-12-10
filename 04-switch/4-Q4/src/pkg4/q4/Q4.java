/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package pkg4.q4;
import java.util.Scanner;

/**
 *
 * @author tata
 */
public class Q4 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
       
        Scanner kb = new Scanner (System.in);
        
        System.out.println("Entera letter: ");
        
        String letter = kb.next();
        
        switch (letter) {
            
            case "a":
            case "e":
            case "i":
            case "o":
            case "u":
                System.out.println("Vowel");
                break;
                
            default:
                System.out.println("Consonant");
                break;
        }
 
    }
    
}
