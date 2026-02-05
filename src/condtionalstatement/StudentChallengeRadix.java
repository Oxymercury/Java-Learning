/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package condtionalstatement;
import java.util.*;
/**
 *
 * @author python
 */
public class StudentChallengeRadix {
    
    public static void main(String arg[]){
        Scanner S = new Scanner(System.in);
        
        System.out.println("Enter The Year:- ");
        
        int year = S.nextInt();
        
        
        if(year % 4 == 0){
            if(year % 100 == 0){
                if(year % 400 == 0){
                    System.out.println("leap Year");
                }
                else{
                    System.out.println("Not A leap Year");
                }
            }
            else{
                System.out.println("leap Year");
            }
        }
        else{
            System.out.println("Not A leap Year");
        }
    }
}
