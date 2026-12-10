/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package exswitch1_drinks.menu;
import java.util.Scanner;

/**
 *
 * @author tata
 */
public class ExSwitch1_DrinksMenu {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner kb = new Scanner(System.in);
        
        System.out.println("Enter option");
        
        int option = kb.nextInt();
        
        switch (option){
            
            case 1: 
                System.out.println("Coffee");
                break;
            
            case 2:
                System.out.println("Tea");
                break;
                
            case 3:
                System.out.println("Juice");
                break;
            
            default:
                System.out.println("Invalid Option");
          
                
        }
               
        
    }
    
}
