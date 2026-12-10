/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package electricity.bill;

import java.util.Scanner;

/**
 *
 * @author tata
 */
public class ElectricityBill {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner kb = new Scanner(System.in);

        System.out.println("Enter units used");

        int units = kb.nextInt();
        double bill;

        if (units <= 100) {
            bill = units * 0.20;

        } else if (units <= 300) {
            bill = units * 0.30;

        } else {
            bill = units * 0.50;

        }
        System.out.println("Total bill :" + bill);

    }

}
