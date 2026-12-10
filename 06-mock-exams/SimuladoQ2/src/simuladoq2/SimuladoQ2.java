/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package simuladoq2;



/**
 *
 * @author tata
 */
public class SimuladoQ2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {

        int total = 0;

        for (int i = 5; i <= 50; i = i + 5) {
            System.out.println("Number: " + i);
            total = total + i;
        }
        System.out.println("Sum: " + total);

    }

}
