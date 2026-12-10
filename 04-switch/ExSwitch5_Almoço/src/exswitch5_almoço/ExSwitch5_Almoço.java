/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package exswitch5_almoço;

import java.util.Scanner;

/**
 *
 * @author tata
 */
public class ExSwitch5_Almoço {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {

        Scanner kb = new Scanner(System.in);

        int pizza = 0;
        int burguer = 0;
        int salad = 0;
        int invalid = 0;

        for (int i = 1; i <= 5; i++) {

            System.out.println("Enter vote (1-3): ");
            int vote = kb.nextInt();

            switch (vote) {

                case 1:
                    pizza++;
                    break;

                case 2:
                    burguer++;
                    break;

                case 3:
                    salad++;
                    break;

                default:
                    invalid++;

            }
        }

        System.out.println("Pizza: " + pizza);
        System.out.println("Burguer: " + burguer);
        System.out.println("Salad: " + salad);
        System.out.println("Invalid: " + invalid);
    }

}
