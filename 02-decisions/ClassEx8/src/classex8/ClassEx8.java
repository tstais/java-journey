/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package classex8;

import java.util.Scanner;

/**
 *
 * @author tata
 */
public class ClassEx8 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {

        Scanner kb = new Scanner(System.in);

        int attempts = 0;
        boolean ok = false;

        if (attempts < 5 && ok == false) {
            System.out.println("Enter your password");

            String password = kb.nextLine();

            if (password.equals("Password")) {
                ok = true;

            } else {
                attempts = attempts + 1;
            }

        }
        if (ok == true) {
            System.out.println("Access granted");

        } else {
            System.out.println("Access denied");
        }
    }

}
