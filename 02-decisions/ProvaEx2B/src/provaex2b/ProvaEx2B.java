/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package provaex2b;
import java.util.Scanner;

/**
 *
 * @author tata
 */
public class ProvaEx2B {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner kb = new Scanner (System.in);
        
        System.out.println("Enter a number");
        
        int num = kb.nextInt();
        if (num>0) {
        System.out.println("Positive");
    } else {
            System.out.println("Not Positive");
    }
        
        
        
    }
    
}
