/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package classex4;

import java.util.Scanner;

/**
 *
 * @author tata
 */
public class ClassEx4 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {

        Scanner kb = new Scanner(System.in);

        System.out.println("Enter full namne: ");

        String fullName = kb.nextLine();
        int space = fullName.indexOf(" ");

        if (space == - 1) {
            System.out.println("Error: full name required");

        } else {
            String first = fullName.substring(0, space);
            String surename = fullName.substring(space + 1);

            if (first.startsWith("F")) {
                first = first + "Séan";

            } else if (first.matches("[AEIOUaeiou].*")) {
                first = "Padraig";

            } else if (first.length() == 8) {
                first = first + "-Mór";

            } else {
                first = first + "-óg";

            }

            if (surename.startsWith("[AEIOUaeiou]")) {
                surename = "Mc" + surename;
            } else {
                surename = "O'" + surename;
                System.out.println("Irish name: " + first + "" + surename);
            }

        }
    }
}
