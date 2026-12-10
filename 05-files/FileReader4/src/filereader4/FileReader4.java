/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package filereader4;
import java.io.FileReader;
import java.util.Scanner;

/**
 *
 * @author tata
 */
public class FileReader4 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        try { 
            
            Scanner in = new Scanner(new FileReader("prices.txt"));
            
            double total = 0;
            int count = 0; 
            
            while (in.hasNextDouble()) { 
                double price = in.nextDouble();
                total = total + price;
                count++;
                
            }
            System.out.println("Items: " + count);
            System.out.println("Total " + total);
            in.close();
            
        } catch (Exception e) {
            System.out.println("File access error!");
        }
    }
    
}
 