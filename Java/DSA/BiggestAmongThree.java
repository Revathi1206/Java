package Java.DSA;
import java.util.*;
public class BiggestAmongThree {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        int b=sc.nextInt();
        int c=sc.nextInt();


        if(a>c && a>b){
            System.out.println("a is the greatest");
        }
        else if(b>c){
            System.out.println("b is the largest");
        }
        else{
            System.out.println("c is the largest");
        }


    }
    
}
