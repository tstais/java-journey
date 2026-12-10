/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package pkg1.q2;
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
        
        System.out.println("Enter temperature");
        
        int temp = kb.nextInt();
        
        if (temp < 0){
            System.out.println("Freezing");
            
        } else if (temp <=15) {
            System.out.println("Cold");
            
        } else if (temp <=25) {
            System.out.println("Warm");
        
        } else {
            System.out.println("Hot");
     }   
           
    }
}
        



    
        

    
        
 

       
