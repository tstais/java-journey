/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package pkg4q.pkg2;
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
        
        System.out.println("Enter day number (1-7): ");
        
        int day = kb.nextInt();
        
        switch (day) {
            
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
                System.out.println("Weekday");
                break;
                
            case 6:
            case 7:
                System.out.println("Weekend");
                break;
                
            default:
                System.out.println("Invalid day");
                break;
        }
    }
    
}
