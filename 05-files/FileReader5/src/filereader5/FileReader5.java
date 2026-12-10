/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package filereader5;

import java.io.FileReader;
import java.util.Scanner;

/**
 *
 * @author tata
 */
public class FileReader5 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {

        try {

            Scanner in = new Scanner(new FileReader("range.txt"));

            int total = 0;
            int inside = 0;

            while (in.hasNextInt()) {
                int current = in.nextInt();
                total++;

                if (current >= 10 && current <= 20) {
                    inside++;
                }

            }
            System.out.println("Numbers read: " + total);
                System.out.println("Between 10 and 20: " + inside);
                in.close();

        } catch (Exception e) {
            System.out.println("File access error");
        }
    }
}
