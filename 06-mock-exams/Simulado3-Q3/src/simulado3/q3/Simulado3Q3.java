/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package simulado3.q3;

import java.io.FileReader;
import java.util.Scanner;

/**
 *
 * @author tata
 */
public class Simulado3Q3 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {

        try {

            int p1 = 0;
            int p2 = 0;
            int p3 = 0;
            int invalid = 0;
            int biggest = 0;

            Scanner in = new Scanner(new FileReader("orders.txt"));

            while (in.hasNextInt()) {

                int code = in.nextInt();
                int qty = in.nextInt();

                switch (code) {

                    case 1:
                        p1 = p1 + qty;
                        break;
                    case 2:
                        p2 = p2 + qty;
                        break;
                    case 3:
                        p3 = p3 + qty;
                        break;
                    default:
                        invalid++;
                        break;
                }

                if (qty > biggest) {
                    biggest = qty;
                }
            }
            in.close();
            System.out.println("Product 1: " + p1);
            System.out.println("Product 2: " + p2);
            System.out.println("Product 3: " + p3);
            System.out.println("Invalid orders: " + invalid);
            System.out.println("Biggest: " + biggest);

        } catch (Exception e) {
            System.out.println("File access error!");
        }
    }
}
