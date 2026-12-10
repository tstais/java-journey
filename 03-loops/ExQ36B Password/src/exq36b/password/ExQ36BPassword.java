/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package exq36b.password;

import java.util.Scanner;

/**
 *
 * @author tata
 */
public class ExQ36BPassword {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {

        Scanner kb = new Scanner(System.in);
        boolean granted = false;

        for (int i = 1; i <= 3 && !granted; i++) {

            System.out.println("Enter Password");

            String pw = kb.nextLine();

            if (pw.equals("Computer123")) {
                System.out.println("Access granted");
                granted = true;

            } else {
                System.out.println("Incorrect password");

            }

        }
        if (!granted) {
            System.out.println("Account Locked");

        }

    }

}
