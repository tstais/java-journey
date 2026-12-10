/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package provaex1f;
import java.util.Scanner;


/**
 *
 * @author tata
 */
public class ProvaEx1F {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner kb = new Scanner (System.in);
        
        System.out.println("What's your name?");
        
        String name = kb.nextLine();
        
        System.out.println("Hours worked?");
        int hours = kb.nextInt();
        
        System.out.println("Pay per hour?");
        
        double rate = kb.nextDouble();
        
        double pay = hours * rate;
        
        System.out.println( name + " earned " + pay);
        
        
        
        
        
        
    }
    
}
