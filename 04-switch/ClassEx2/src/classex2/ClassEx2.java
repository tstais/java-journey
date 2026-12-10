/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package classex2;
import java.util.Scanner;

/**
 *
 * @author tata
 */
public class ClassEx2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        Scanner kb = new Scanner(System.in);
        
        System.out.println("Enter option (1-3): ");
        int option = kb.nextInt();
        
        switch (option) { 
            
            case 1:
                System.out.println("You will get an a Espresso");
                break;
                
            case 2:
                System.out.println("You will get a Latte");
                break;
                
            case 3: 
                System.out.println("You will get a Capuccino");
                break;
                
            default:
                System.out.println("Invalid option");
                break;
                
        }
    }
    
}
