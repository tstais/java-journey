/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package exswitch4_calculadora;
import java.util.Scanner;

/**
 *
 * @author tata
 */
public class ExSwitch4_Calculadora {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        Scanner kb = new Scanner(System.in);
        
        System.out.println("Enter first number");
        
        int a = kb.nextInt();
        System.out.println("Enter second number");
        
        int b = kb.nextInt();
        System.out.println("Enter operator");
        
        String op = kb.next();
        
        switch (op) { 
            
            case "+": 
                System.out.println("Result: " + (a + b));
                break;
                
            case "-":
                System.out.println("Result: " + (a - b));
                break;
                
            case "*":
                System.out.println("Result: " + (a * b));
                break;
                
            default:
                System.out.println("Invalid Operator");
                
        }
       
    }
    
}
