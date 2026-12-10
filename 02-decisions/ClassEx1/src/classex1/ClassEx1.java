/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package classex1;
import java.util.Scanner;

/**
 *
 * @author tata
 */
public class ClassEx1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        Scanner kb = new Scanner(System.in);
        
        System.out.println("Enter speed: ");
        int speed = kb.nextInt();
        
        if (speed < 30) {
        System.out.println("You are goig to slowly");
        
      
        } else if (speed <= 120) {
            System.out.println("Thank you for drive safely");
        
        } else {
            System.out.println("You are speeding. We will send you a speeding fine to pay");
        
        }
        
    }
    
}
