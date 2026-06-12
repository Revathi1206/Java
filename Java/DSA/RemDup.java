package Java.DSA;

import java.util.*;

public class RemDup {

    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int arr[]=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }

        int p1=0;
        int p2=0;

        while(p2<n){
            if(arr[p2]>arr[p1]){
                 arr[++p1]=arr[p2];
                 
            }
            else p2+=1;
        }
        for(int i=0;i<n;i++) System.out.println(arr[i]);
    }
    
}
