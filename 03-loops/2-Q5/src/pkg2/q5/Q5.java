/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package pkg2.q5;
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
        
        int total =0; 
        
        for (int i = 1; i <= 5; i++) {
            
            System.out.println("Enter a number: ");
            int x = kb.nextInt();
            total = total + x;
            
        }
        System.out.println("Total: " + total);
        System.out.println("Average: " + total / 5.0);
        
    }
    
}
