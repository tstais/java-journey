/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package provaex1extra;
import java.util.Scanner;


/**
 *
 * @author tata
 */
public class ProvaEx1Extra {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
        Scanner kb = new Scanner(System.in);
        
        System.out.println("What did you buy?");
        
        String item = kb.nextLine();
        System.out.println("What is the price?");
        
        double price = kb.nextDouble();
        
        System.out.println("How many?");
        
        int qty = kb.nextInt();
        
        double total = price * qty;
        
        System.out.println("Total for" + item + ":" + total);
    }
    
}
