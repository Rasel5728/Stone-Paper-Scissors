
package stone_paper_scissors;

import java.util.Random;
import java.util.Scanner;

/**
 *
 * @author Rasel
 */
public class Game {
    public static void main(String[] args) {
        
    
    Scanner input=new Scanner(System.in);
    
    Random random=new Random();
    
    int random_value=random.nextInt(3) + 1;
    
    boolean x=true;
    while(x){
        System.out.println("Choice among\n1.Stone\n2.paper\n3.Scissors\n4.exit game");
        int user_input=input.nextInt();
        
        boolean exp=false;
        if(user_input>3 || user_input<=0){
        exp=true;
        }
        while(exp){
            System.out.println("Invalid number");
            System.out.println("Choice among\n1.Stone\n2.paper\n3.Scissors\n4.exit game");
            if(user_input<=3 || user_input>0){
            exp=false;
            
            }

        }       
        
        if(user_input==random_value){
            System.out.println("Draw");
        }else if(user_input<random_value){
            System.out.println("You win");
        }else if(user_input>random_value){
            System.out.println("Computer win");
        }else if(user_input==4){
        x=false;
        }
    }
    
    } 
}
