/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package pkg4.q3;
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
        
        System.out.println("Enter size (S/M/L): ");
        
        String size = kb.next();
        
        int price = 0;
        
        switch (size) { 
            
            case "S":
                price =5;
                break;
                
            case "M":
                price = 7;
                break;
                
            case "L":
                price = 9;
                break;
                
            default:
                System.out.println("Invalid size");
                break;
                
        }
        System.out.println("Price: " + price);
    }
    
}
