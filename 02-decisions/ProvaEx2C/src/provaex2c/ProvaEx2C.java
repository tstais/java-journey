/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package provaex2c;
import java.util.Scanner;
/**
 *
 * @author tata
 */
public class ProvaEx2C {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner kb = new Scanner(System.in);
        
        System.out.println("Enter the password");
        
        String pw = kb.nextLine();
        
        if (pw.equals("Java123")){
            System.out.println("Acess garanted");
        } else {
            System.out.println("Acess Denied");
        }
    }
    
}
