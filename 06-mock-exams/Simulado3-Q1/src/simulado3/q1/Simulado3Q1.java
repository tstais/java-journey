/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package simulado3.q1;
import java.util.Scanner;

/**
 *
 * @author tata
 */
public class Simulado3Q1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
       
        Scanner kb = new Scanner(System.in);
        
        int price = 0; 
        
        System.out.println("Enter size (1-4: ");
        int size = kb.nextInt();
        
        System.out.println("Extra cheese (yes/no): ");
        String cheese = kb.next(); 
        
        if (size < 1 || size > 4) { 
            
        }
        
        switch (size) {
            
            case 1:
                price = 8;
                break;
                
            case 2:
                price = 10;
                
            case 3:
            case 4:
                price = 12;
                
        } if (cheese.equals("yes"))
            price = price + 2;
        
        System.out.println("Price: " + price);
        
    }
}

        
    


  
