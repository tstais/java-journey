/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package pkg3.q5;
import java.util.Scanner;


/**
 *
 * @author tata
 */
public class Q5 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        Scanner kb = new Scanner (System.in); 
        
        int pass = 0;
        int fail = 0;
        int best = 0;
        
        for (int i = 1; i <= 5; i++) {
            
            System.out.println("Enter mark: ");
            int mark = kb.nextInt();
            
            if (mark >= 40) { 
                pass++; 
                
            } else {
                fail++;
                
            } if (mark > best) {
                best = mark;
                    
            }
        }
        System.out.println("Passed: " +pass);
        System.out.println("Failed: " + fail);
        System.out.println("Best mark: " + best);
    }
    
}
