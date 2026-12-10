/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package provaex2e;
import java.util.Scanner;
/**
 *
 * @author tata
 */
public class ProvaEx2E {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner kb = new Scanner(System.in);
        
        System.out.println("Enter a number");
        int number = kb.nextInt();
        
        if (number % 2==0) {
            System.out.println("Even");
        }else{ 
            System.out.println("Odd");
        }
        
        
    
    }
    
}
