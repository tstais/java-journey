/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package proveex2d;

import java.util.Scanner;

/**
 *
 * @author tata
 */
public class ProveEx2D {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner kb = new Scanner(System.in);

        System.out.println("Enter the price");
        double price = kb.nextDouble();

        if (price >= 100) {
            double total = price * 0.9;
            System.out.println("Total: " + total);
        } else {
            System.out.println("Not Discount");
        }

    }
}
