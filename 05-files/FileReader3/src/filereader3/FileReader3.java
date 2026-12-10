/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package filereader3;
import java.io.FileReader;
import java.util.Scanner;

/**
 *
 * @author tata
 */
public class FileReader3 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        try { 
            
            Scanner in = new Scanner(new FileReader("nums.txt"));
            
            int evenSum = 0;
            int oddCount = 0;
            
            while (in.hasNextInt()) {
                
                int current = in.nextInt();
                
                if (current % 2 == 0) {
                    evenSum = evenSum + current;
                    
                } else {
                    oddCount++;

                } 
            } 
            System.out.println("Even sum: " + evenSum);
            System.out.println("Odd count: " + oddCount);
            in.close();
            
        } catch (Exception e) {
            System.out.println("File access error!");
        }
    }
    
}
