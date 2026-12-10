/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package pkg3.q2;
import java.util.Scanner;

/**
 *
 * @author tata
 */
public class Q2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        Scanner kb = new Scanner(System.in);
        
        int max = 0;
        
        for (int i = 1; i <= 5; i++) {
            System.out.println("Enter number: ");
            
            int x = kb.nextInt(); 
            
            if (x > max) {
                max = x;
            }
        }
        System.out.println("Largest: " + max);
    }  
}
