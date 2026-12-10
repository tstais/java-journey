/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package exq3b;

/**
 *
 * @author tata
 */
public class ExQ3B {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        int sum3 =0;
        int count5=0; 
        
        for (int i =1; i<=20; i++){
            
            if (i % 3 == 0){
                sum3 = sum3 + i;
                System.out.println(i + " is a multiple of 3");
            } else if (i % 5 == 0) {
                count5++;
                System.out.println(i + " is a multiplke of 5");
                
            }          
        }
        
        System.out.println("Sum of 3s: " + sum3);
        System.out.println("Count of 5s: " + count5);
    }
}
    

