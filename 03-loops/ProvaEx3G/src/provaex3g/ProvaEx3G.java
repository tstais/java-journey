/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package provaex3g;

import java.util.Scanner;

/**
 *
 * @author tata
 */
public class ProvaEx3G {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner kb = new Scanner(System.in);

        System.out.println("How many times?");

        int n = kb.nextInt();

        for (int i = 1; i <= n; i++) {
            System.out.println("Hello!");
        }
    }

}
