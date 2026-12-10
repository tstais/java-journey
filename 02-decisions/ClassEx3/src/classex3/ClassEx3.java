/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package classex3;

import java.util.Scanner;

/**
 *
 * @author tata
 */
public class ClassEx3 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {

        Scanner kb = new Scanner(System.in);

        System.out.println("Enter mobile number: ");
        String phone = kb.next();

        if (phone.length() == 10) {

            if (phone.startsWith("085") || phone.startsWith("086") || phone.startsWith("087")) {

                if (phone.matches("[0-9]+")) {
                    System.out.println("Valid mobile number");
                } else {
                    System.out.println("Invalid mobile number");
                }

            } else {
                System.out.println("Invalid mobile number");
            }

        } else {
            System.out.println("Invalid mobile number");
        }
    
    }
}
