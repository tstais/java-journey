/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package desafio1.decisions;
import java.util.Scanner;

/**
 *
 * @author tata
 */
public class Desafio1Decisions {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        Scanner kb = new Scanner(System.in); 
        
        System.out.println("Enter your age");
        int age = kb.nextInt();
        
        System.out.println("Are you a member (yes/no): ");
        
        String member = kb.next();
        
        if (age <5) {
            System.out.println("Free entry");
            
        } else if (age <18)
            System.out.println("Child ticket");
            
        if (age < 65 && member.equals("yes")) {
            System.out.println("Member ticket");
            
        } else if (age <65) {
            System.out.println("Adult Ticket");
        
        } else { 
            System.out.println("Senior ticket");
       
        }
    }
}
        

