
package condtionalstatement;
import java.util.*;

public class CondtionalStatement {
    public static void main(String[] args) {
        Scanner S = new Scanner(System.in);
        
        System.out.println("Enter the Marks Of three Subject :- ");
        int mark1 = S.nextInt(),mark2 = S.nextInt(),mark3 = S.nextInt();
        
        double avg = (mark1 + mark2 + mark3)/3;
        System.out.println("Your Grade is");
        if(avg >= 70){
            System.out.println("A");
        }
        else if(avg < 70 && avg >= 60){
            System.out.println("B");
        }
        else if(avg < 60 && avg >= 50){
            System.out.println("C");
        }
        else if(avg < 50 && avg >= 40){
            System.out.println("D");
        }
        else{
            System.out.println("F");
        }
    }
    
}
