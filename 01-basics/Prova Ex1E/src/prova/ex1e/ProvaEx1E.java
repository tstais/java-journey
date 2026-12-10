/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package prova.ex1e;
import java.util.Scanner;

/**
 *
 * @author tata
 */
public class ProvaEx1E {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner kb = new Scanner(System.in);
        
        System.out.println("Temperature in Celcius?");
        
        double celcius = kb.nextDouble();
        
        double farenheit = celcius * 9 / 5 + 32;
        
        System.out.println(celcius + "C is " + farenheit + " F ");
                
              
    }
    
}
