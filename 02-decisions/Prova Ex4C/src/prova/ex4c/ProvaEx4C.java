/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package prova.ex4c;

import java.util.Scanner;

/**
 *
 * @author tata
 */
public class ProvaEx4C {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {

        Scanner kb = new Scanner(System.in);

        int sum = 0;
        int evens = 0;

        System.out.println("Enter a number");

        int num = kb.nextInt();
        sum = sum + num;

        if (num % 2 == 0) {
            evens++;

        }
        System.out.println("Sum: " + sum);
        System.out.println("Evens: " + evens);
    }
}
