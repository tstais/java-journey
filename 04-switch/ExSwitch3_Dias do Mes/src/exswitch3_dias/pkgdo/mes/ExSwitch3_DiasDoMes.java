/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package exswitch3_dias.pkgdo.mes;
import java.util.Scanner;
/**
 *
 * @author tata
 */
public class ExSwitch3_DiasDoMes {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner kb = new Scanner(System.in);
         
        System.out.println("Enter a month (1-12):");
        
        int month = kb.nextInt();
        
        switch (month) {
            
            case 4:
            case 6:
            case 9:
            case 11:
            System.out.println("30 Days");
            break;
            
            case 2:
                System.out.println("28 Days");
                break; 
                
            case 1:
            case 3:
            case 5:
            case 7:
            case 8:
            case 10:
            case 12:
                System.out.println("31 Days");
                break;
                
            default: 
                System.out.println("Invalid month");
  
        }
    }
    
}
