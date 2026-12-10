/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package provaex1g;
import java.util.Scanner;

/**
 *
 * @author tata
 */
public class ProvaEx1G {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner kb = new Scanner(System.in);
        
        System.out.println("Enter a");
        
        int a = kb.nextInt();
        
        System.out.println("Enter b");
        
        int b = kb.nextInt();
        
        int temp = a;
        
        a=b;
        
        b=temp;
        
        System.out.println(" a = " + a + " b = " +b);
    }
    
}
