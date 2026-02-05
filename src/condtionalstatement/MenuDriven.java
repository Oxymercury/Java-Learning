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
public class MenuDriven {
    public static void main(String arg[]){
        Scanner S = new Scanner(System.in);
        
        System.out.println("Menu Option");
        System.out.println("ADD /n SUB /n MUL /n Div ");
        
        System.out.println("Enter Your Two Number :-");
        
        int Num1 , Num2;
        
        Num1 = S.nextInt();
        Num2 = S.nextInt();
            
        System.out.print("Enter Your Option In Word :-");
        String option;
        option = S.next();
        
        switch(option){
            case "ADD":
                System.out.println("Answer :- " + (Num1 + Num2));
                break;
            case "SUB":
                System.out.println("Answer :- " + (Num1 - Num2));
                break;
            case "MUL":
                System.out.println("Answer :- " + (Num1 * Num2));
                break;
            case "DIV":
                System.out.println("Answer :- " + (Num1 / Num2));
                break;
            default:
                System.out.println("Wrong Option");
        }
    }
}
