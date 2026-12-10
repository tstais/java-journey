/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package color.project;

import java.util.Scanner;

/**
 *
 * @author tata
 */
public class ColorProject {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner mySC = new Scanner(System.in);
        String name;
        
        System.out.println("What's your name?");
        name = mySC.nextLine();
        System.out.println("Oh that's a nice name " + name );
        
        String quest;
               
        System.out.println("So now, I would like to know what's your quest?");
        quest = mySC.nextLine();
        System.out.println("That's amazing! I know you'll get tehre");
        
        String colour;
        System.out.println("My last question for you today, what's your favorite color?");
        colour = mySC.nextLine();
        System.out.println("Oh really? It's also my faviorite colour");
      
        
        
        
                
             
       
    }
    
}
