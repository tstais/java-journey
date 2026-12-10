/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package pkg4q.pkg1;
import java.util.Scanner;


/**
 *
 * @author tata
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        Scanner kb = new Scanner(System.in); 
        
        System.out.println("Enter color: ");
        
        String color = kb.next();
        
        switch (color) {
            
            case "red":
                System.out.println("Stop");
                break;
                
            case "yellow":
                System.out.println("Get ready");
                break;
                
            case "green":
                System.out.println("Go");
                break;
                
            default:
                System.out.println("Invalid color");
        }
        
    }
    
}
