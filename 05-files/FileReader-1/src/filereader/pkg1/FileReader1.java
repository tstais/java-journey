/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package filereader.pkg1;

import java.io.FileReader;
import java.util.Scanner;

/**
 *
 * @author tata
 */
public class FileReader1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {

        try {

            Scanner in = new Scanner(new FileReader("scores.txt"));

            int count = 0;

            while (in.hasNextInt()) {

                int current = in.nextInt();
                count++;

            }
            System.out.println("Numbers read: " + count);
            
            in.close();
            
        } catch (Exception e) {
            System.out.println("File access error!");
        }
    }

}
