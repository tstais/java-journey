/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ex4.exam.results;

import java.util.Scanner;

/**
 *
 * @author tata
 */
public class EX4ExamResults {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner kb = new Scanner(System.in);

        System.out.println("Enter your exam mark");

        int mark = kb.nextInt();
        if (mark < 40) {
            System.out.println("Fail");

        } else if (mark <= 69) {
            System.out.println("Pass");
        } else if (mark <= 89) {
            System.out.println("Merit");

        } else {
            System.out.println("Distinction");
        }

    }

}
