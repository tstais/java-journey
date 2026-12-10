/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package simulado3.q2;

import java.util.Scanner;

/**
 *
 * @author tata
 */
public class Simulado3Q2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {

        Scanner kb = new Scanner(System.in);

        System.out.println("Enter limit: ");
        int limit = kb.nextInt();

        int count = 0;
        int sum = 0;

        for (int p = 1; p <= limit; p = p * 2) {

            System.out.println("Power: " + p);
            count = count + 1;
            sum = sum + p;
        }

        System.out.println("Count: " + count);
        System.out.println("Sum: " + sum);

    }

}
