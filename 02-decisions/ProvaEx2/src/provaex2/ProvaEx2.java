/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package provaex2;
import java.util.Scanner;


/**
 *
 * @author tata
 */
public class ProvaEx2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner kb = new Scanner (System.in);
        
        System.out.println("Enter your mark");
        int mark = kb.nextInt();
        
        if (mark >=40) { 
            System.out.println("Pass");
        } else { 
            System.out.println("Fail");
        }
        
       
    }
    
}
