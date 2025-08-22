
package Exercise10_12;

import java.util.*;
public class RollDoubles {
    public static void main(String args[]){
        Random rand=new Random();
        int tries=0;
        int roll1,roll2;
        do{
         roll1=rand.nextInt(6)+1;
         roll2=rand.nextInt(6)+1;
         tries++;
         System.out.println("Roll "+tries+" : "+roll1+" and "+roll2);
        }while(roll1!=roll2);
        System.out.println("You rolled doubles after "+tries+" tries!");
    }
}
