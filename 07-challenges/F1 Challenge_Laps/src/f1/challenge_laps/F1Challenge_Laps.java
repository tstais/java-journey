/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package f1.challenge_laps;
import java.util.Scanner;
import java.io.FileReader;

/**
 *
 * @author tata
 */
public class F1Challenge_Laps {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        try {
            
            int ferrari = 0;
            int mclaren = 0;
            int mercedes = 0;
            int redbull = 0;
            int invalid = 0;
            int slow = 0;
            int fastest = 999;
            
            String fastestTeam = "none";
            
            Scanner in = new Scanner(new FileReader("laps.txt"));
            
            while (in.hasNextInt()) {
                int code = in.nextInt();
                int time = in.nextInt();
                String teamName = "";
                
                switch (code) {
                    
                    case 1:
                        ferrari ++;
                        teamName = "Ferrari";
                        break;
                        
                    case 2:
                        mclaren++;
                        teamName = "Mclaren";
                        break;
                        
                    case 3:
                        mercedes++;
                        teamName = "Mercedes";
                                break;
                                
                    case 4:
                        redbull++;
                        teamName = "Red Bull";
                        break;
                                
                    default:
                        invalid++;
                        break;               
                }
                
                if (code >= 1 && code <= 4 && time < fastest) {
                    fastest = time;
                    fastestTeam = teamName;
                   
                }
                if (code >= 1 && code <= 4 && time > 100) {
                    slow++;
                }
            } 
            in.close();
            System.out.println("Ferrari: " + ferrari);
            System.out.println("McLaren: " + mclaren);
            System.out.println("Mercedes: " + mercedes);
            System.out.println("Red Bull: " + redbull);
            System.out.println("Invalid laps: " + invalid);
            System.out.println("Slow laps: " + slow);
            System.out.println("Fastest: " + fastest);
            System.out.println("Team: " + fastestTeam);
            
            
        } catch  (Exception e) {
            System.out.println("File access error!");
        }
    }
    
}
