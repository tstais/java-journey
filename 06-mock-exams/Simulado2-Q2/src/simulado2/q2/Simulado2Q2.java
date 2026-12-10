/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package simulado2.q2;
import java.util.Scanner;

/**
 *
 * @author tata
 */
public class Simulado2Q2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        Scanner kb = new Scanner(System.in);
        
        System.out.println("Enter a number: ");
        int n = kb.nextInt();
        int total = 0;
       
       for (int i = 1; i <= n; i++) {
           
           System.out.println(i + " squared is " + i * i);
           total = total + i * i;
       }
       
        System.out.println("Total: " + total);
        
    }
    
}
