/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package pkg2.q3;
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
        
        Scanner kb = new Scanner (System.in);
        System.out.println("Enter a number: ");
        
        int n = kb.nextInt();
        int sum = 0;
        
        for (int i = 1; i <= n; i++) { 
            sum = sum + i;
        }
        System.out.println("Sum: " + sum);
        
        
    }
    
}
