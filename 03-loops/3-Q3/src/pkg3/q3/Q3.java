/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package pkg3.q3;
import java.util.Scanner;

/**
 *
 * @author tata
 */
public class Q3 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        Scanner kb = new Scanner(System.in); 
        
        int count = 0;
        int total = 0;
        
        for (int i = 1; i <= 5; i++) {
            
            System.out.println("Enter number");
            int x = kb.nextInt(); 
            
            if (x >= 10) {
                count ++;
                total = total + x; 
            }
        }
        
        System.out.println("Count: " + count);
        System.out.println("Total: " + total);
    }
    
}
