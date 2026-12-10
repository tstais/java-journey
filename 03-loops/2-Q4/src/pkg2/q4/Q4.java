/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package pkg2.q4;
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
        
        System.out.println("Enter a number: ");
        
        int num = kb.nextInt();
        
        for (int i = 1; i <= 10; i++) { 
            System.out.println(num + " x " + i + " = " + (num * i));
            
        }
        System.out.println("End of table");
        
        
    }
    
}
