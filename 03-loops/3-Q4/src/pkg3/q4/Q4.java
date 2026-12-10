/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package pkg3.q4;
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
        
        Scanner kb = new Scanner(System.in);
        
        int count = 0;
        
        for (int i = 1; i <= 20; i++) { 
            
            if (i % 3 == 0) {
                System.out.println("Multiple: " + i);
                count++;
                
            }
        }
        System.out.println("Total multiples: " + count);
    }
    
}
