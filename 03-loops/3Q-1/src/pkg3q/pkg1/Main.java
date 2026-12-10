/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package pkg3q.pkg1;

import java.util.Scanner;

/**
 *
 * @author tata
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {

        Scanner kb = new Scanner(System.in);

        int even = 0;
        int odd = 0;

        for (int i = 1; i <= 5; i++) {

            System.out.println("Enter number: ");
            int x = kb.nextInt();

            if (x % 2 == 0) {
                even++;

            } else {
                odd++;
            }
        }
        System.out.println("Even: " + even);
        System.out.println("Odd: " + odd);

    }

}
