/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ex6a;
import java.util.Scanner;


/**
 *
 * @author tata
 */
public class Ex6A {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner kb = new Scanner(System.in);

        System.out.println("Enter password");

        String pw = kb.nextLine();

        if (pw.equals("Computer123")) {

            System.out.println("Access granted");
        }

          else { 
            System.out.println("Incorrect password");
    }
}
    

}
