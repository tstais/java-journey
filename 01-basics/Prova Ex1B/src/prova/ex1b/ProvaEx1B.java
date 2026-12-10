/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package prova.ex1b;
import java.util.Scanner;

/**
 *
 * @author tata
 */
public class ProvaEx1B {
    
    

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner kb = new Scanner(System.in);
        
        System.out.println("Enter the width");
        int width = kb.nextInt();
        
        System.out.println("Enter the height");
        int height = kb.nextInt();
        
        int area = width * height;
        
        System.out.println("The area is " + area);
    }
    
}
