/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package pkg1.q4;
import java.util.Scanner;


/**
 *
 * @author tata
 */
public class Q4 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        Scanner kb = new Scanner(System.in); 
        
        System.out.println("Enter username: ");
        String username = kb.next();
        
        System.out.println("Enter password: ");
        String password = kb.next();
        
        if (username.equals("admin") && password.equals("1234")) {
            
            System.out.println("Welcome admin");
            
        } else { 
            System.out.println("Acess denied");
        }
        
    }
    
}
