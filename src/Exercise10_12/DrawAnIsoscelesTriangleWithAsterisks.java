
package Exercise10_12;
import java.util.Scanner;
public class DrawAnIsoscelesTriangleWithAsterisks {
    public static void main(String args[]){
        Scanner keyboard=new Scanner(System.in);
        System.out.print("Enter the height h of an isosceles triangle:");
        int h=keyboard.nextInt();
        System.out.println("Output: ");
        for(int i=1;i<=h;i++){
            //khoang trang
            for(int j=1;j<=h-i;j++){
                System.out.print(" ");
            }
            //dau sao va khoang trang ben trong
            for(int k=1;k<=2*i-1;k++){
                if(k==1||k==2*i-1||i==h){
                    System.out.print("*");
                }else{
                    System.out.print(" ");
                }
            }
            System.out.println();
            
        } 
                
    }
}
