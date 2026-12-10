/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package prova.ex1;
import java.util.Scanner;

/**
 *
 * @author tata
 */
public class ProvaEx1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner kb = new Scanner(System.in);
        
        System.out.println("Whats your name?");
        
        String name = kb.nextLine();
         
        System.out.println("How old are you?");
        int age = kb.nextInt();
                
                       
       int nextYear = age + 1;
       
        System.out.println(" Hi " + name + " you will be " + nextYear );
        
        
        
    }
  
    
    
}
