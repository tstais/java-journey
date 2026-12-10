/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package filereader2;
import java.io.FileReader;
import java.util.Scanner;

/**
 *
 * @author tata
 */
public class Filereader2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        try {
            
            Scanner in = new Scanner(new FileReader ("temps.txt"));
            
            int smallest = 1000;
            
            while (in.hasNextInt()) {
                
                int current = in.nextInt();
                
                if (current < smallest) {
                    smallest = current;
                    
                }
            } System.out.println("Smallest: " +smallest);
            in.close();
            
        } catch (Exception e) {
            System.out.println("File access error!");
            
        }
    }
    
}
