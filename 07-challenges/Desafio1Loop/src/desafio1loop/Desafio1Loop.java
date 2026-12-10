/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package desafio1loop;

import java.util.Scanner;

/**
 *
 * @author tata
 */
public class Desafio1Loop {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {

        Scanner kb = new Scanner(System.in);

        int hot = 0;
        int cold = 0;
        int highest = 0;

        for (int i = 1; i <= 6; i++) {

            System.out.println("Enter temperature: ");
            int temp = kb.nextInt();

            if (temp > 25) {
                hot++;
            }

            if (temp < 10) {
                cold++;

            }
            
            if (temp > highest) {
                highest = temp;
            }

        }
        System.out.println("Hot days: " + hot);
        System.out.println("Cold days: " + cold);
        System.out.println("Highest: " + highest);
    }
}

