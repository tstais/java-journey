/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package provaexq3b;

/**
 *
 * @author tata
 */
public class ProvaExQ3B {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {

        int sum3 = 0;
        int count5 = 0;

        for (int i = 1; i <= 20; i++) {

            if (i % 3 == 0) {
                System.out.println(i + " is a multiple of 3");
                sum3 = sum3 + i;

            } else if (i % 5 == 0) {
                System.out.println(i + " is a multiple of 5");
                count5++;

            }

        }

        System.out.println("Sum of 3s:" + sum3);
        System.out.println("Count of 5s" + count5);

    }

}
