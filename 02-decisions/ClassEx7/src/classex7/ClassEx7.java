/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package classex7;
import java.util.Scanner;

/**
 *
 * @author tata
 */
public class ClassEx7 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        Scanner kb = new Scanner(System.in);
        
        System.out.println("Do you have a pet(Y/N)?");
        
        String answer = kb.next();
        
        if (answer.equals("Y") || (answer.equals("N"))) {
            
            if (answer.equals("Y")) {
                System.out.println("Awwwn pets are great!");
                
            }
            } if (answer.equals("N")) {
                System.out.println("Maybe one day you will get a pet");
                
              
            }
          
        }
    }
    

