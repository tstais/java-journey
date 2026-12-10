/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package simulado2.q1;

import java.util.Scanner;

/**
 *
 * @author tata
 */
public class Simulado2Q1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {

        Scanner kb = new Scanner(System.in);

        System.out.println("Enter weight: ");
        int weight = kb.nextInt();

        System.out.println("Enter country: ");
        String country = kb.next();

        if (weight <= 0) {
            System.out.println("Invalid weight");

        } else if (country.equals("Ireland") || country.equals("UK")) {

            if (weight <= 5) {
                System.out.println("Standart shipping");

            } else {
                System.out.println("Heavy shipping");
            }

        }

    }

}
